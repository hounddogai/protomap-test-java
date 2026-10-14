package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingConsolidationDraftPolicies {
    private PendingConsolidationDraftPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingConsolidationDraft() {
        Policy policy = Retries.defaultPolicy("pending-consolidation-draft");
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

    /** Puts a pending consolidation draft code in its canonical PCD- form. */
    public static String normalizePendingConsolidationDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCD-")) {
            return clean;
        }
        return String.format("PCD-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergePendingConsolidationDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double pendingConsolidationDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.49;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
