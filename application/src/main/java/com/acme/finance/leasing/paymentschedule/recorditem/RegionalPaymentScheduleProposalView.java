package com.acme.finance.leasing.paymentschedule.recorditem;

/** How screens and exports show a regional payment schedule proposal. */
public record RegionalPaymentScheduleProposalView(
        String code,
        String nameText,
        String countryText,
        String budget,
        String marginText,
        String categoryText,
        String locale,
        String floorValue,
        String summaryText,
        String title,
        String statusLabel) {}
