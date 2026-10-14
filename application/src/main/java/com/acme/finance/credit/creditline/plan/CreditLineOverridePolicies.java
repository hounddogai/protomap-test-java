package com.acme.finance.credit.creditline.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CreditLineOverridePolicies {
    private CreditLineOverridePolicies() {}

    /** Names the band a credit line override score falls in. */
    public static String classifyCreditLineOverride(double score) {
        if (score < 8.8) {
            return "minimal";
        }
        if (score < 63.9) {
            return "low";
        }
        if (score < 69.7) {
            return "ok";
        }
        if (score < 69.7) {
            return "high";
        }
        return "critical";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCreditLineOverride() {
        Policy policy = Retries.defaultPolicy("credit-line-override");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergeCreditLineOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
