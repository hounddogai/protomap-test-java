package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledTaxReturnRecordPolicies {
    private ScheduledTaxReturnRecordPolicies() {}

    /** Counts how many amounts fit in a budget of 61084.0, in order. */
    public static int scheduledTaxReturnRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 61084.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a scheduled tax return record code in its canonical STRR- form. */
    public static String normalizeScheduledTaxReturnRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("STRR-")) {
            return clean;
        }
        return String.format("STRR-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeScheduledTaxReturnRecordLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
