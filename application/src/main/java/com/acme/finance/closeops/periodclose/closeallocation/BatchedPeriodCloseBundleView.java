package com.acme.finance.closeops.periodclose.closeallocation;

/** How screens and exports show a batched period close bundle. */
public record BatchedPeriodCloseBundleView(
        String codeText,
        String labelText,
        String maximum,
        String costCenter,
        String floorValue,
        String capacity,
        String statusLabel) {}
