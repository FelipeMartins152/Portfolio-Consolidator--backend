package com.github.felipemartins152.consolidator.controller;

import com.github.felipemartins152.consolidator.controller.request.user.ChangePasswordRequest;
import com.github.felipemartins152.consolidator.controller.request.user.EditProfileUserRequest;
import com.github.felipemartins152.consolidator.controller.request.user.SignUpUserRequest;
import com.github.felipemartins152.consolidator.controller.response.user.SignUpUserResponse;
import com.github.felipemartins152.consolidator.controller.response.user.UserResponse;
import com.github.felipemartins152.consolidator.security.domain.UserSecurity;
import com.github.felipemartins152.consolidator.service.user.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.crypto.spec.OAEPParameterSpec;

import java.util.Optional;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.OK;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    private final SignUpUserService signUpUserService;

    private final EditProfileUserService editProfileUserService;

    private final ChangePasswordUserService changePasswordUserService;

    private final DeleteUserService deleteUserService;

    private final UserProfileService userProfileService;

    @PostMapping
    @ResponseStatus(CREATED)
    public SignUpUserResponse signUpUser (@Valid @RequestBody SignUpUserRequest signUpUserRequest){
        return signUpUserService.signUpUser(signUpUserRequest);
    }

    @GetMapping
    @ResponseStatus(OK)
    public UserResponse userData(@AuthenticationPrincipal UserSecurity user){
        return userProfileService.userProfileData(user.getId());
    }

    @PutMapping("/edit-profile")
    @ResponseStatus(OK)
    public void editProfileUser(@AuthenticationPrincipal UserSecurity user,
                                @Valid @RequestBody EditProfileUserRequest request){
        editProfileUserService.editProfileUser(user.getId(), request);
    }

    @PatchMapping("/change-password")
    @ResponseStatus(OK)
    public void changePassword(@AuthenticationPrincipal UserSecurity user,
                               @Valid @RequestBody ChangePasswordRequest request){
        changePasswordUserService.changePasswordUser(user.getId(), request);
    }

    @DeleteMapping
    @ResponseStatus(OK)
    public void deleteUser(@AuthenticationPrincipal UserSecurity user){
        deleteUserService.removeAccount(user.getId());
    }

}