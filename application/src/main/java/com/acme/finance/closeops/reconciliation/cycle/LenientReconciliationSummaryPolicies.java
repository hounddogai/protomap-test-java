package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientReconciliationSummaryPolicies {
    private LenientReconciliationSummaryPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientReconciliationSummary() {
        Policy policy = Retries.defaultPolicy("lenient-reconciliation-summary");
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

    public static List<String> mergeLenientReconciliationSummaryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a lenient reconciliation summary code in its canonical LRS- form. */
    public static String normalizeLenientReconciliationSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LRS-")) {
            return clean;
        }
        return String.format("LRS-%s", clean.replace(" ", "-"));
    }
}
