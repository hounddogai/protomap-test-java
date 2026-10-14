package com.acme.finance.investor.nav.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedNavProposalPolicies {
    private BatchedNavProposalPolicies() {}

    public static String batchedNavProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static List<String> mergeBatchedNavProposalLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a batched nav proposal code in its canonical BNP- form. */
    public static String normalizeBatchedNavProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BNP-")) {
            return clean;
        }
        return String.format("BNP-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 59057.0, in order. */
    public static int batchedNavProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 59057.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
