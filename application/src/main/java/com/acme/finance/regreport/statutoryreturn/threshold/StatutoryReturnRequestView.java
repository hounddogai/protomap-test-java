package com.acme.finance.regreport.statutoryreturn.threshold;

/** How screens and exports show a statutory return request. */
public record StatutoryReturnRequestView(
        String code,
        String label,
        String sequence,
        String windowDays,
        String capacity,
        String principal,
        String statusLabel) {}
