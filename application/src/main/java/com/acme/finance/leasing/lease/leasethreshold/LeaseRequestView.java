package com.acme.finance.leasing.lease.leasethreshold;

/** How screens and exports show a lease request. */
public record LeaseRequestView(
        String code,
        String name,
        String unitText,
        String glAccount,
        String interestRate,
        String principalText,
        String capacity,
        String statusLabel) {}
