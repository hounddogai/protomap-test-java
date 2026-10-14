package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationReviewPolicies {
    private PerformanceObligationReviewPolicies() {}

    /** Names the band a performance obligation review score falls in. */
    public static String classifyPerformanceObligationReview(double score) {
        if (score < 36.2) {
            return "high";
        }
        if (score < 68.3) {
            return "elevated";
        }
        if (score < 70.2) {
            return "critical";
        }
        return "minimal";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePerformanceObligationReview() {
        Policy policy = Retries.defaultPolicy("performance-obligation-review");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergePerformanceObligationReviewLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a performance obligation review code in its canonical POR- form. */
    public static String normalizePerformanceObligationReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("POR-")) {
            return clean;
        }
        return String.format("POR-%s", clean.replace(" ", "-"));
    }
}
