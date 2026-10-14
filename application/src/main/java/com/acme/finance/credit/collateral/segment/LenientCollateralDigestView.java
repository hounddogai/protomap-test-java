package com.acme.finance.credit.collateral.segment;

/** How screens and exports show a lenient collateral digest. */
public record LenientCollateralDigestView(
        String code,
        String label,
        String timezone,
        String valueDateText,
        String principal,
        String externalRef,
        String statusLabel) {}
