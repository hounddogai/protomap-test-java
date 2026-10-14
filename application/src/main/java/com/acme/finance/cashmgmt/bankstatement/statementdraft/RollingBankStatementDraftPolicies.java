package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RollingBankStatementDraftPolicies {
    private RollingBankStatementDraftPolicies() {}

    /** Names the band a rolling bank statement draft score falls in. */
    public static String classifyRollingBankStatementDraft(double score) {
        if (score < 3.7) {
            return "minimal";
        }
        if (score < 16.9) {
            return "high";
        }
        if (score < 41.5) {
            return "critical";
        }
        return "ok";
    }

    public static int rollingBankStatementDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static List<String> mergeRollingBankStatementDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String rollingBankStatementDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
