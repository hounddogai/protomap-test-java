package com.acme.finance.revrec.schedule.globalschedulebatch;

/** How screens and exports show a adaptive schedule forecast. */
public record AdaptiveScheduleForecastView(
        String codeText,
        String nameText,
        String checksum,
        String floorValue,
        String durationMinutes,
        String archived,
        String invoiceRef,
        String statusLabel) {}
