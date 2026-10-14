package com.acme.finance.regreport.submission.profile;

/** How screens and exports show a submission profile. */
public record SubmissionProfileView(
        String code,
        String titleText,
        String entityCode,
        String retries,
        String phone,
        String revision,
        String fiscalPeriodText,
        String floorValue,
        String approvalLimit,
        String glAccountText,
        String statusLabel) {}
