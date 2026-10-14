package com.acme.finance.cashmgmt.sweep.manifest;

/** How screens and exports show a sweep manifest. */
public record SweepManifestView(
        String codeText,
        String titleText,
        String checksum,
        String category,
        String approvalLimit,
        String ownerIdText,
        String statusLabel) {}
