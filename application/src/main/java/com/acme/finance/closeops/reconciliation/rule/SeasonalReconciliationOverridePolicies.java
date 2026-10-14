package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalReconciliationOverridePolicies {
    private SeasonalReconciliationOverridePolicies() {}

    public static List<String> mergeSeasonalReconciliationOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a seasonal reconciliation override score falls in. */
    public static String classifySeasonalReconciliationOverride(double score) {
        if (score < 21.1) {
            return "critical";
        }
        if (score < 85.3) {
            return "watch";
        }
        return "medium";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalReconciliationOverride() {
        Policy policy = Retries.defaultPolicy("seasonal-reconciliation-override");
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

    /** Puts a seasonal reconciliation override code in its canonical SRO- form. */
    public static String normalizeSeasonalReconciliationOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRO-")) {
            return clean;
        }
        return String.format("SRO-%s", clean.replace(" ", "-"));
    }
}
