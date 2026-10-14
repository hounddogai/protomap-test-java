package com.acme.finance.taxops.provision.window;

/** How screens and exports show a provision policy. */
public record ProvisionPolicyView(
        String code,
        String title,
        String discount,
        String quantityText,
        String windowDays,
        String statusLabel) {}
