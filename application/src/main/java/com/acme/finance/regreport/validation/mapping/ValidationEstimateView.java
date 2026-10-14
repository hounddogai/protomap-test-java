package com.acme.finance.regreport.validation.mapping;

/** How screens and exports show a validation estimate. */
public record ValidationEstimateView(
        String code,
        String nameText,
        String pinned,
        String taxRateText,
        String approved,
        String exposureText,
        String statusLabel) {}
