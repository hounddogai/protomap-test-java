package com.acme.finance.cashmgmt.bankstatement.manifest;

/** How screens and exports show a bank statement manifest. */
public record BankStatementManifestView(
        String code,
        String labelText,
        String glAccount,
        String cost,
        String threshold,
        String marginText,
        String rate,
        String maximumText,
        String archived,
        String statusLabel) {}
