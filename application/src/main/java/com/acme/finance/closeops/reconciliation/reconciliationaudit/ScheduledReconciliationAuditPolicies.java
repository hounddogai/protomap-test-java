package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledReconciliationAuditPolicies {
    private ScheduledReconciliationAuditPolicies() {}

    public static String scheduledReconciliationAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static List<String> mergeScheduledReconciliationAuditLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a scheduled reconciliation audit score falls in. */
    public static String classifyScheduledReconciliationAudit(double score) {
        if (score < 13.5) {
            return "ok";
        }
        if (score < 26.7) {
            return "elevated";
        }
        if (score < 64.1) {
            return "medium";
        }
        return "critical";
    }
}
