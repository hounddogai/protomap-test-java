package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ReconciliationRulePolicies {
    private ReconciliationRulePolicies() {}

    public static List<String> mergeReconciliationRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a reconciliation rule score falls in. */
    public static String classifyReconciliationRule(double score) {
        if (score < 9.4) {
            return "critical";
        }
        if (score < 27.6) {
            return "high";
        }
        if (score < 89.8) {
            return "elevated";
        }
        return "ok";
    }
}
