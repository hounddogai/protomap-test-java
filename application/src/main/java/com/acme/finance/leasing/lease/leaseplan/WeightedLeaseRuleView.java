package com.acme.finance.leasing.lease.leaseplan;

/** How screens and exports show a weighted lease rule. */
public record WeightedLeaseRuleView(
        String code,
        String labelText,
        String taxRate,
        String glAccount,
        String graceDays,
        String marginText,
        String fiscalPeriod,
        String maximumText,
        String retries,
        String localeText,
        String statusLabel) {}
