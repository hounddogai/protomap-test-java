package com.acme.finance.leasing.lease.plan;

/** How screens and exports show a lease estimate. */
public record LeaseEstimateView(
        String code,
        String labelText,
        String quantity,
        String description,
        String ownerIdText,
        String counterparty,
        String statusLabel) {}
