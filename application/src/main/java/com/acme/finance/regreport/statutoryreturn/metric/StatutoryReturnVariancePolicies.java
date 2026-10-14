package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnVariancePolicies {
    private StatutoryReturnVariancePolicies() {}

    /** Puts a statutory return variance code in its canonical SRV- form. */
    public static String normalizeStatutoryReturnVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRV-")) {
            return clean;
        }
        return String.format("SRV-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 13416.0, in order. */
    public static int statutoryReturnVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 13416.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int statutoryReturnVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    public static List<String> mergeStatutoryReturnVarianceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
