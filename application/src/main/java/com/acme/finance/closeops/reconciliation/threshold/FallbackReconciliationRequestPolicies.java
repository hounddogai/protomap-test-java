package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackReconciliationRequestPolicies {
    private FallbackReconciliationRequestPolicies() {}

    public static List<String> mergeFallbackReconciliationRequestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackReconciliationRequest() {
        Policy policy = Retries.defaultPolicy("fallback-reconciliation-request");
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

    /** Puts a fallback reconciliation request code in its canonical FRR- form. */
    public static String normalizeFallbackReconciliationRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FRR-")) {
            return clean;
        }
        return String.format("FRR-%s", clean.replace(" ", "-"));
    }

    public static int fallbackReconciliationRequestSpan(int start, int end) {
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
