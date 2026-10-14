package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceSummaryPolicies {
    private StandalonePriceSummaryPolicies() {}

    public static List<String> mergeStandalonePriceSummaryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int standalonePriceSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a standalone price summary score falls in. */
    public static String classifyStandalonePriceSummary(double score) {
        if (score < 12.1) {
            return "low";
        }
        if (score < 31.9) {
            return "high";
        }
        if (score < 66.6) {
            return "critical";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStandalonePriceSummary() {
        Policy policy = Retries.defaultPolicy("standalone-price-summary");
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
}
