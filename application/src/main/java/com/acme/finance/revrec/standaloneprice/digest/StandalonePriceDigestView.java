package com.acme.finance.revrec.standaloneprice.digest;

/** How screens and exports show a standalone price digest. */
public record StandalonePriceDigestView(
        String code,
        String name,
        String bookingDate,
        String endsAt,
        String version,
        String discount,
        String expiresAtText,
        String principal,
        String createdAtText,
        String statusLabel) {}
