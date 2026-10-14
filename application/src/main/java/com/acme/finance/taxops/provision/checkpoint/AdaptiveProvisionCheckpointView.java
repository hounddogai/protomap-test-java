package com.acme.finance.taxops.provision.checkpoint;

/** How screens and exports show a adaptive provision checkpoint. */
public record AdaptiveProvisionCheckpointView(
        String code,
        String nameText,
        String amount,
        String costCenterText,
        String title,
        String statusLabel) {}
