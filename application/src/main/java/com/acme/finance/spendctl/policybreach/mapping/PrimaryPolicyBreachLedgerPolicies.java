package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryPolicyBreachLedgerPolicies {
    private PrimaryPolicyBreachLedgerPolicies() {}

    public static List<String> mergePrimaryPolicyBreachLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a primary policy breach ledger score falls in. */
    public static String classifyPrimaryPolicyBreachLedger(double score) {
        if (score < 19.8) {
            return "elevated";
        }
        if (score < 21.6) {
            return "medium";
        }
        if (score < 62.6) {
            return "high";
        }
        if (score < 98.1) {
            return "low";
        }
        return "minimal";
    }
}
