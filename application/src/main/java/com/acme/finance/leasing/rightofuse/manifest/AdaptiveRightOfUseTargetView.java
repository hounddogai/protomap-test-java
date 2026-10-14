package com.acme.finance.leasing.rightofuse.manifest;

/** How screens and exports show a adaptive right of use target. */
public record AdaptiveRightOfUseTargetView(
        String code,
        String labelText,
        String approved,
        String summary,
        String phoneText,
        String amount,
        String createdAt,
        String taxRate,
        String statusLabel) {}
