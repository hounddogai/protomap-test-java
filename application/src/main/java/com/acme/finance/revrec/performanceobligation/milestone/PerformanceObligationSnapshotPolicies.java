package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationSnapshotPolicies {
    private PerformanceObligationSnapshotPolicies() {}

    public static List<String> mergePerformanceObligationSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePerformanceObligationSnapshot() {
        Policy policy = Retries.defaultPolicy("performance-obligation-snapshot");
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

    /** Puts a performance obligation snapshot code in its canonical POS- form. */
    public static String normalizePerformanceObligationSnapshotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("POS-")) {
            return clean;
        }
        return String.format("POS-%s", clean.replace(" ", "-"));
    }
}
