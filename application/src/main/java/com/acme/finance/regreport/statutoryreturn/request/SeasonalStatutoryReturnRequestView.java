package com.acme.finance.regreport.statutoryreturn.request;

/** How screens and exports show a seasonal statutory return request. */
public record SeasonalStatutoryReturnRequestView(
        String code,
        String title,
        String floorValue,
        String tenorDays,
        String entityCode,
        String active,
        String statusLabel) {}
