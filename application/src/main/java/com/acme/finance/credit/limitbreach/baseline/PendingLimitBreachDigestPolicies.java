package com.acme.finance.credit.limitbreach.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingLimitBreachDigestPolicies {
    private PendingLimitBreachDigestPolicies() {}

    /** Puts a pending limit breach digest code in its canonical PLBD- form. */
    public static String normalizePendingLimitBreachDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PLBD-")) {
            return clean;
        }
        return String.format("PLBD-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergePendingLimitBreachDigestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 75355.0, in order. */
    public static int pendingLimitBreachDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 75355.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
