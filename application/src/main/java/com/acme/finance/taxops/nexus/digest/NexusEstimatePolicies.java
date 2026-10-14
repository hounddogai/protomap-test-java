package com.acme.finance.taxops.nexus.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusEstimatePolicies {
    private NexusEstimatePolicies() {}

    /** Counts how many amounts fit in a budget of 67000.0, in order. */
    public static int nexusEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 67000.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeNexusEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a nexus estimate code in its canonical NE- form. */
    public static String normalizeNexusEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NE-")) {
            return clean;
        }
        return String.format("NE-%s", clean.replace(" ", "-"));
    }
}
