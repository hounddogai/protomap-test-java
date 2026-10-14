package com.acme.finance.leasing.remeasurement.rollup;

/** How screens and exports show a remeasurement notice. */
public record RemeasurementNoticeView(
        String code,
        String name,
        String floorValueText,
        String channelText,
        String expiresAtText,
        String score,
        String statusLabel) {}
