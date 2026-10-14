package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackValidationSnapshotPolicies {
    private FallbackValidationSnapshotPolicies() {}

    /** Puts a fallback validation snapshot code in its canonical FVS- form. */
    public static String normalizeFallbackValidationSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FVS-")) {
            return clean;
        }
        return String.format("FVS-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeFallbackValidationSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackValidationSnapshot() {
        Policy policy = Retries.defaultPolicy("fallback-validation-snapshot");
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

    /** Names the band a fallback validation snapshot score falls in. */
    public static String classifyFallbackValidationSnapshot(double score) {
        if (score < 64.3) {
            return "minimal";
        }
        if (score < 81.3) {
            return "medium";
        }
        return "ok";
    }
}
