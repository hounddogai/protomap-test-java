package com.acme.finance.leasing.renewal.group;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class RegionalRenewalNoticePolicies {
    private RegionalRenewalNoticePolicies() {}

    public static String regionalRenewalNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a regional renewal notice code in its canonical RRN- form. */
    public static String normalizeRegionalRenewalNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RRN-")) {
            return clean;
        }
        return String.format("RRN-%s", clean.replace(" ", "-"));
    }

    /** Names the band a regional renewal notice score falls in. */
    public static String classifyRegionalRenewalNotice(double score) {
        if (score < 44.7) {
            return "watch";
        }
        if (score < 47.3) {
            return "minimal";
        }
        if (score < 74.5) {
            return "elevated";
        }
        if (score < 98.6) {
            return "critical";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 341.0, in order. */
    public static int regionalRenewalNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 341.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
