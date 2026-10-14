package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class BatchedPeriodCloseClaimPolicies {
    private BatchedPeriodCloseClaimPolicies() {}

    /** Puts a batched period close claim code in its canonical BPCC- form. */
    public static String normalizeBatchedPeriodCloseClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BPCC-")) {
            return clean;
        }
        return String.format("BPCC-%s", clean.replace(" ", "-"));
    }

    public static String batchedPeriodCloseClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
