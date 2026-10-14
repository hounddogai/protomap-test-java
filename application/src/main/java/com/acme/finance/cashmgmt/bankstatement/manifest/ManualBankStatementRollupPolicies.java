package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ManualBankStatementRollupPolicies {
    private ManualBankStatementRollupPolicies() {}

    /** Counts how many amounts fit in a budget of 81719.0, in order. */
    public static int manualBankStatementRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 81719.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a manual bank statement rollup score falls in. */
    public static String classifyManualBankStatementRollup(double score) {
        if (score < 1.9) {
            return "medium";
        }
        if (score < 18.0) {
            return "elevated";
        }
        if (score < 37.4) {
            return "critical";
        }
        if (score < 50.7) {
            return "ok";
        }
        return "low";
    }

    public static List<String> mergeManualBankStatementRollupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
