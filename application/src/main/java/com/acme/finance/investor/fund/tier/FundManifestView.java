package com.acme.finance.investor.fund.tier;

/** How screens and exports show a fund manifest. */
public record FundManifestView(String code, String label, String segment, String retriesText, String statusLabel) {}
