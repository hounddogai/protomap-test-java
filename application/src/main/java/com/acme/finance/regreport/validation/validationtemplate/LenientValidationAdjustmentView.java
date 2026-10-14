package com.acme.finance.regreport.validation.validationtemplate;

/** How screens and exports show a lenient validation adjustment. */
public record LenientValidationAdjustmentView(
        String code,
        String name,
        String timezone,
        String unit,
        String versionText,
        String costCenter,
        String discountText,
        String amount,
        String statusLabel) {}
