package com.acme.finance.investor.capitalcall.request;

/** How screens and exports show a global capital call reservation. */
public record GlobalCapitalCallReservationView(
        String code,
        String title,
        String cost,
        String priority,
        String locale,
        String approvedText,
        String statusLabel) {}
