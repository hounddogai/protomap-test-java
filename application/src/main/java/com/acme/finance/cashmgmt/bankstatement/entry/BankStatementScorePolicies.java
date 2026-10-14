package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BankStatementScorePolicies {
    private BankStatementScorePolicies() {}

    public static int bankStatementScoreSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    public static List<String> mergeBankStatementScoreLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a bank statement score score falls in. */
    public static String classifyBankStatementScore(double score) {
        if (score < 56.1) {
            return "low";
        }
        if (score < 90.7) {
            return "elevated";
        }
        return "ok";
    }

    public static String bankStatementScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
