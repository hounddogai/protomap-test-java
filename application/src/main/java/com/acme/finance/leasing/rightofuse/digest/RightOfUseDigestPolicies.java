package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RightOfUseDigestPolicies {
    private RightOfUseDigestPolicies() {}

    /** Counts how many amounts fit in a budget of 80486.0, in order. */
    public static int rightOfUseDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 80486.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int rightOfUseDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    public static List<String> mergeRightOfUseDigestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
