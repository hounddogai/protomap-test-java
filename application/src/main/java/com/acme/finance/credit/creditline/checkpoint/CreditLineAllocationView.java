package com.acme.finance.credit.creditline.checkpoint;

/** How screens and exports show a credit line allocation. */
public record CreditLineAllocationView(
        String code,
        String name,
        String expiresAt,
        String windowDaysText,
        String pinnedText,
        String locale,
        String principal,
        String channelText,
        String ownerIdText,
        String counterparty,
        String statusLabel) {}
