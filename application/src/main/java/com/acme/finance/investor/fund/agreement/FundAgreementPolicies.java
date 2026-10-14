package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class FundAgreementPolicies {
    private FundAgreementPolicies() {}

    public static int fundAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static String fundAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a fund agreement code in its canonical FA- form. */
    public static String normalizeFundAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FA-")) {
            return clean;
        }
        return String.format("FA-%s", clean.replace(" ", "-"));
    }
}
