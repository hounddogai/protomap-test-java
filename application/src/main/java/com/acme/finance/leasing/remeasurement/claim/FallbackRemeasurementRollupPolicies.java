package com.acme.finance.leasing.remeasurement.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackRemeasurementRollupPolicies {
    private FallbackRemeasurementRollupPolicies() {}

    /** Puts a fallback remeasurement rollup code in its canonical FRR- form. */
    public static String normalizeFallbackRemeasurementRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FRR-")) {
            return clean;
        }
        return String.format("FRR-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeFallbackRemeasurementRollupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackRemeasurementRollup() {
        Policy policy = Retries.defaultPolicy("fallback-remeasurement-rollup");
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
