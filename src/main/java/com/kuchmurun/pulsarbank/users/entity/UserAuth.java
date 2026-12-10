package com.kuchmurun.pulsarbank.users.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "users_auth")
@Setter
@Getter
@NoArgsConstructor
public class UserAuth {

    @Id
    @Column(name = "user_id")
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "login", nullable = false, length = 35, unique = true)
    private String login;

    @Column(name = "password_hash", nullable = false, length = 60)
    private String passwordHash;

}
