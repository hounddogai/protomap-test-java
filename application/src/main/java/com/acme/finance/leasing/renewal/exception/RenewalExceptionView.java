package com.acme.finance.leasing.renewal.exception;

/** How screens and exports show a renewal exception. */
public record RenewalExceptionView(
        String code,
        String titleText,
        String nameText,
        String priority,
        String ceiling,
        String statusLabel) {}
