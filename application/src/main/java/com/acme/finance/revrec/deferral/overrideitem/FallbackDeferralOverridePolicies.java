package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackDeferralOverridePolicies {
    private FallbackDeferralOverridePolicies() {}

    /** Counts how many amounts fit in a budget of 76138.0, in order. */
    public static int fallbackDeferralOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 76138.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int fallbackDeferralOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static List<String> mergeFallbackDeferralOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a fallback deferral override code in its canonical FDO- form. */
    public static String normalizeFallbackDeferralOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FDO-")) {
            return clean;
        }
        return String.format("FDO-%s", clean.replace(" ", "-"));
    }
}
