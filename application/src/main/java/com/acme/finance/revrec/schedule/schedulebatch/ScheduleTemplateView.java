package com.acme.finance.revrec.schedule.schedulebatch;

/** How screens and exports show a schedule template. */
public record ScheduleTemplateView(
        String codeText,
        String title,
        String attempts,
        String glAccount,
        String minimum,
        String expiresAtText,
        String endsAt,
        String updatedAt,
        String statusLabel) {}
