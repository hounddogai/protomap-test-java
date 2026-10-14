package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryStandalonePriceTargetPolicies {
    private PrimaryStandalonePriceTargetPolicies() {}

    public static List<String> mergePrimaryStandalonePriceTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int primaryStandalonePriceTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Names the band a primary standalone price target score falls in. */
    public static String classifyPrimaryStandalonePriceTarget(double score) {
        if (score < 27.8) {
            return "high";
        }
        if (score < 47.1) {
            return "low";
        }
        if (score < 52.2) {
            return "elevated";
        }
        if (score < 60.8) {
            return "medium";
        }
        return "minimal";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryStandalonePriceTarget() {
        Policy policy = Retries.defaultPolicy("primary-standalone-price-target");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
