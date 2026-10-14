package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LeaseRequestPolicies {
    private LeaseRequestPolicies() {}

    public static String leaseRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a lease request code in its canonical LR- form. */
    public static String normalizeLeaseRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LR-")) {
            return clean;
        }
        return String.format("LR-%s", clean.replace(" ", "-"));
    }
}
