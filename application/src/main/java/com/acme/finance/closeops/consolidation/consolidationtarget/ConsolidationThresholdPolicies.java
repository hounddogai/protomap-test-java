package com.acme.finance.closeops.consolidation.consolidationtarget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationThresholdPolicies {
    private ConsolidationThresholdPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeConsolidationThreshold() {
        Policy policy = Retries.defaultPolicy("consolidation-threshold");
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

    /** Names the band a consolidation threshold score falls in. */
    public static String classifyConsolidationThreshold(double score) {
        if (score < 18.6) {
            return "elevated";
        }
        if (score < 20.5) {
            return "medium";
        }
        if (score < 62.3) {
            return "low";
        }
        if (score < 91.0) {
            return "critical";
        }
        return "high";
    }

    public static List<String> mergeConsolidationThresholdLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a consolidation threshold code in its canonical CT- form. */
    public static String normalizeConsolidationThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CT-")) {
            return clean;
        }
        return String.format("CT-%s", clean.replace(" ", "-"));
    }
}
