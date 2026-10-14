package com.acme.finance.leasing.lease.exception;

/** How screens and exports show a lease exception. */
public record LeaseExceptionView(
        String code,
        String title,
        String attempts,
        String minimum,
        String principal,
        String amountText,
        String glAccountText,
        String statusLabel) {}
