package com.acme.finance.spendctl.spendlimit.target;

/** How screens and exports show a spend limit target. */
public record SpendLimitTargetView(
        String code,
        String label,
        String floorValue,
        String limitText,
        String sequence,
        String name,
        String description,
        String statusLabel) {}
