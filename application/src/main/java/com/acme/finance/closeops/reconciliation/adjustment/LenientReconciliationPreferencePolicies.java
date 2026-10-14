package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientReconciliationPreferencePolicies {
    private LenientReconciliationPreferencePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientReconciliationPreference() {
        Policy policy = Retries.defaultPolicy("lenient-reconciliation-preference");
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

    /** Names the band a lenient reconciliation preference score falls in. */
    public static String classifyLenientReconciliationPreference(double score) {
        if (score < 2.2) {
            return "high";
        }
        if (score < 76.7) {
            return "medium";
        }
        return "watch";
    }

    public static List<String> mergeLenientReconciliationPreferenceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a lenient reconciliation preference code in its canonical LRP- form. */
    public static String normalizeLenientReconciliationPreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LRP-")) {
            return clean;
        }
        return String.format("LRP-%s", clean.replace(" ", "-"));
    }
}
