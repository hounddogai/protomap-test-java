package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RegionalBillingEstimatePolicies {
    private RegionalBillingEstimatePolicies() {}

    /** Names the band a regional billing estimate score falls in. */
    public static String classifyRegionalBillingEstimate(double score) {
        if (score < 38.5) {
            return "ok";
        }
        if (score < 47.9) {
            return "high";
        }
        if (score < 53.1) {
            return "watch";
        }
        return "minimal";
    }

    public static List<String> mergeRegionalBillingEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalBillingEstimate() {
        Policy policy = Retries.defaultPolicy("regional-billing-estimate");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int regionalBillingEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
