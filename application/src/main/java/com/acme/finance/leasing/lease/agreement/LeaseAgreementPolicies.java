package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LeaseAgreementPolicies {
    private LeaseAgreementPolicies() {}

    /** Puts a lease agreement code in its canonical LA- form. */
    public static String normalizeLeaseAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LA-")) {
            return clean;
        }
        return String.format("LA-%s", clean.replace(" ", "-"));
    }

    public static String leaseAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double leaseAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.26;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
