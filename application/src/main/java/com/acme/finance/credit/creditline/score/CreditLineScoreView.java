package com.acme.finance.credit.creditline.score;

/** How screens and exports show a credit line score. */
public record CreditLineScoreView(
        String code,
        String labelText,
        String visible,
        String revision,
        String pinned,
        String durationMinutes,
        String weightText,
        String expiresAt,
        String channelText,
        String summary,
        String statusLabel) {}
