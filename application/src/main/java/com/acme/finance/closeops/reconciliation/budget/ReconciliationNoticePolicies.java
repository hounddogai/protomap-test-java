package com.acme.finance.closeops.reconciliation.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ReconciliationNoticePolicies {
    private ReconciliationNoticePolicies() {}

    public static int reconciliationNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 82081.0, in order. */
    public static int reconciliationNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 82081.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a reconciliation notice score falls in. */
    public static String classifyReconciliationNotice(double score) {
        if (score < 14.9) {
            return "low";
        }
        if (score < 26.1) {
            return "medium";
        }
        return "minimal";
    }

    public static List<String> mergeReconciliationNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
