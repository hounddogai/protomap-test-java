package com.acme.finance.regreport.submission.submissionrequest;

/** How screens and exports show a weighted submission assignment. */
public record WeightedSubmissionAssignmentView(
        String code,
        String name,
        String entityCode,
        String phone,
        String startsAt,
        String approvalLimit,
        String amount,
        String visibleText,
        String statusLabel) {}
