package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralDraftPolicies {
    private DeferralDraftPolicies() {}

    /** Counts how many amounts fit in a budget of 79572.0, in order. */
    public static int deferralDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79572.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a deferral draft code in its canonical DD- form. */
    public static String normalizeDeferralDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DD-")) {
            return clean;
        }
        return String.format("DD-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeDeferralDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
