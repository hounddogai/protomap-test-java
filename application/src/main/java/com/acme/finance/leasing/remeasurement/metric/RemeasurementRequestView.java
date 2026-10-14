package com.acme.finance.leasing.remeasurement.metric;

/** How screens and exports show a remeasurement request. */
public record RemeasurementRequestView(
        String code,
        String label,
        String entityCodeText,
        String counterparty,
        String priority,
        String nameText,
        String glAccount,
        String tenorDays,
        String quantity,
        String attemptsText,
        String visible,
        String statusLabel) {}
