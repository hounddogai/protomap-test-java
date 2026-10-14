package com.acme.finance.investor.fund.variance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RollingFundSnapshotPolicies {
    private RollingFundSnapshotPolicies() {}

    /** Puts a rolling fund snapshot code in its canonical RFS- form. */
    public static String normalizeRollingFundSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RFS-")) {
            return clean;
        }
        return String.format("RFS-%s", clean.replace(" ", "-"));
    }

    public static String rollingFundSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
