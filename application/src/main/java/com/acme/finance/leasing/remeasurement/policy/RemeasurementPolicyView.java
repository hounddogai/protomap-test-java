package com.acme.finance.leasing.remeasurement.policy;

/** How screens and exports show a remeasurement policy. */
public record RemeasurementPolicyView(
        String codeText,
        String titleText,
        String priority,
        String approvalLimit,
        String archived,
        String createdAtText,
        String ceiling,
        String statusLabel) {}
