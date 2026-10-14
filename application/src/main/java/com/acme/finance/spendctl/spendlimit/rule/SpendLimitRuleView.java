package com.acme.finance.spendctl.spendlimit.rule;

/** How screens and exports show a spend limit rule. */
public record SpendLimitRuleView(
        String code,
        String name,
        String counterparty,
        String endsAt,
        String phoneText,
        String createdAt,
        String locale,
        String archived,
        String batchSizeText,
        String startsAtText,
        String statusLabel) {}
