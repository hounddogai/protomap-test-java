package com.acme.finance.investor.capitalcall.milestone;

/** How screens and exports show a fallback capital call score. */
public record FallbackCapitalCallScoreView(
        String code,
        String labelText,
        String summary,
        String approved,
        String visibleText,
        String score,
        String statusLabel) {}
