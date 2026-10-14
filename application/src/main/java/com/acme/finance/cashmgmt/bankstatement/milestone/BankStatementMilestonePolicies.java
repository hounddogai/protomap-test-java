package com.acme.finance.cashmgmt.bankstatement.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BankStatementMilestonePolicies {
    private BankStatementMilestonePolicies() {}

    /** Counts how many amounts fit in a budget of 6567.0, in order. */
    public static int bankStatementMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 6567.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int bankStatementMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a bank statement milestone score falls in. */
    public static String classifyBankStatementMilestone(double score) {
        if (score < 17.6) {
            return "critical";
        }
        if (score < 18.9) {
            return "watch";
        }
        if (score < 29.0) {
            return "high";
        }
        if (score < 33.6) {
            return "elevated";
        }
        return "ok";
    }

    public static List<String> mergeBankStatementMilestoneLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
