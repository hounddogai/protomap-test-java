package com.acme.finance.regreport.validation.claim;

/** How screens and exports show a global validation digest. */
public record GlobalValidationDigestView(
        String code,
        String nameText,
        String ownerId,
        String glAccount,
        String labelText,
        String ratio,
        String capacity,
        String descriptionText,
        String statusLabel) {}
