package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackProvisionRecordPolicies {
    private FallbackProvisionRecordPolicies() {}

    /** Puts a fallback provision record code in its canonical FPR- form. */
    public static String normalizeFallbackProvisionRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FPR-")) {
            return clean;
        }
        return String.format("FPR-%s", clean.replace(" ", "-"));
    }

    public static String fallbackProvisionRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static List<String> mergeFallbackProvisionRecordLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 83692.0, in order. */
    public static int fallbackProvisionRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 83692.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
