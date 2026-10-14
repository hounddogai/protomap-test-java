package com.acme.finance.regreport.submission.adjustment;

/** How screens and exports show a submission plan. */
public record SubmissionPlanView(
        String codeText,
        String label,
        String interestRate,
        String version,
        String locale,
        String weight,
        String name,
        String pinned,
        String statusLabel) {}
