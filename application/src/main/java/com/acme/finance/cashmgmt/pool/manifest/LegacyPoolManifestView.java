package com.acme.finance.cashmgmt.pool.manifest;

/** How screens and exports show a legacy pool manifest. */
public record LegacyPoolManifestView(
        String codeText,
        String labelText,
        String entityCode,
        String attempts,
        String counterparty,
        String ledgerCode,
        String quantity,
        String limitText,
        String locale,
        String statusLabel) {}
