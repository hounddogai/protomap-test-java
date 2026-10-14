package com.acme.finance.taxops.provision.provisionprofile;

/** How screens and exports show a provision adjustment. */
public record ProvisionAdjustmentView(
        String codeText,
        String nameText,
        String bookingDate,
        String attempts,
        String phone,
        String startsAtText,
        String costCenterText,
        String contactEmail,
        String threshold,
        String statusLabel) {}
