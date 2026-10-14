package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledStatutoryReturnRecordPolicies {
    private ScheduledStatutoryReturnRecordPolicies() {}

    public static List<String> mergeScheduledStatutoryReturnRecordLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a scheduled statutory return record code in its canonical SSRR- form. */
    public static String normalizeScheduledStatutoryReturnRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SSRR-")) {
            return clean;
        }
        return String.format("SSRR-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 1697.0, in order. */
    public static int scheduledStatutoryReturnRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 1697.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
