package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledTaxLotAuditPolicies {
    private ScheduledTaxLotAuditPolicies() {}

    /** Puts a scheduled tax lot audit code in its canonical STLA- form. */
    public static String normalizeScheduledTaxLotAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("STLA-")) {
            return clean;
        }
        return String.format("STLA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 28898.0, in order. */
    public static int scheduledTaxLotAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 28898.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeScheduledTaxLotAuditLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
