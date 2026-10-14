package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CollateralMappingPolicies {
    private CollateralMappingPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCollateralMapping() {
        Policy policy = Retries.defaultPolicy("collateral-mapping");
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

    public static List<String> mergeCollateralMappingLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a collateral mapping score falls in. */
    public static String classifyCollateralMapping(double score) {
        if (score < 13.0) {
            return "elevated";
        }
        if (score < 60.5) {
            return "low";
        }
        if (score < 93.5) {
            return "critical";
        }
        return "ok";
    }

    public static int collateralMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
