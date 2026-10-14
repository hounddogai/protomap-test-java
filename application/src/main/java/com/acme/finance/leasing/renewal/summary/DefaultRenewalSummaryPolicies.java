package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultRenewalSummaryPolicies {
    private DefaultRenewalSummaryPolicies() {}

    /** Puts a default renewal summary code in its canonical DRS- form. */
    public static String normalizeDefaultRenewalSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DRS-")) {
            return clean;
        }
        return String.format("DRS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a default renewal summary score falls in. */
    public static String classifyDefaultRenewalSummary(double score) {
        if (score < 56.8) {
            return "critical";
        }
        if (score < 79.1) {
            return "minimal";
        }
        return "high";
    }

    public static List<String> mergeDefaultRenewalSummaryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 20698.0, in order. */
    public static int defaultRenewalSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 20698.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
