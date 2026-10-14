package com.acme.finance.revrec.deferral.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DeferralNoticePolicies {
    private DeferralNoticePolicies() {}

    /** Counts how many amounts fit in a budget of 62596.0, in order. */
    public static int deferralNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 62596.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int deferralNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    public static List<String> mergeDeferralNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
