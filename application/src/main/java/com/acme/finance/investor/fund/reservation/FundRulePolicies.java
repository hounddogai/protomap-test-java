package com.acme.finance.investor.fund.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FundRulePolicies {
    private FundRulePolicies() {}

    public static int fundRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a fund rule score falls in. */
    public static String classifyFundRule(double score) {
        if (score < 31.0) {
            return "critical";
        }
        if (score < 44.3) {
            return "minimal";
        }
        if (score < 44.9) {
            return "medium";
        }
        if (score < 98.6) {
            return "ok";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFundRule() {
        Policy policy = Retries.defaultPolicy("fund-rule");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergeFundRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
