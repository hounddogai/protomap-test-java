package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredReconciliationLedgerPolicies {
    private TieredReconciliationLedgerPolicies() {}

    /** Puts a tiered reconciliation ledger code in its canonical TRL- form. */
    public static String normalizeTieredReconciliationLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TRL-")) {
            return clean;
        }
        return String.format("TRL-%s", clean.replace(" ", "-"));
    }

    /** Names the band a tiered reconciliation ledger score falls in. */
    public static String classifyTieredReconciliationLedger(double score) {
        if (score < 38.8) {
            return "low";
        }
        if (score < 69.2) {
            return "elevated";
        }
        return "high";
    }

    public static List<String> mergeTieredReconciliationLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String tieredReconciliationLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
