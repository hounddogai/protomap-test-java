package com.acme.finance.cashmgmt.pool.mapping;

/** How screens and exports show a pool policy. */
public record PoolPolicyView(
        String code,
        String title,
        String archivedText,
        String batchSize,
        String externalRef,
        String maximum,
        String weight,
        String channel,
        String endsAt,
        String statusLabel) {}
