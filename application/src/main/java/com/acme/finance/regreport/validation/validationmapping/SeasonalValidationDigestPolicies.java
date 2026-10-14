package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalValidationDigestPolicies {
    private SeasonalValidationDigestPolicies() {}

    /** Puts a seasonal validation digest code in its canonical SVD- form. */
    public static String normalizeSeasonalValidationDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SVD-")) {
            return clean;
        }
        return String.format("SVD-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeSeasonalValidationDigestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 2380.0, in order. */
    public static int seasonalValidationDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 2380.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int seasonalValidationDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
