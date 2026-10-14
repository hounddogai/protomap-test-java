package com.acme.finance.revrec.contract.quota;

/** How screens and exports show a legacy contract forecast. */
public record LegacyContractForecastView(
        String codeText,
        String title,
        String checksum,
        String pinned,
        String attempts,
        String maximum,
        String statusLabel) {}
