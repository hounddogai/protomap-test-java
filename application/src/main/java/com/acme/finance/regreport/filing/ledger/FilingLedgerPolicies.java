package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.numbers.Numbers;

public final class FilingLedgerPolicies {
    private FilingLedgerPolicies() {}

    public static String filingLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double filingLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.26;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
