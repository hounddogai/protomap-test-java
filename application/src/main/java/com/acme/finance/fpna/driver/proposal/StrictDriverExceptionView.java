package com.acme.finance.fpna.driver.proposal;

/** How screens and exports show a strict driver exception. */
public record StrictDriverExceptionView(
        String codeText,
        String nameText,
        String startsAt,
        String segment,
        String approvalLimit,
        String weight,
        String statusLabel) {}
