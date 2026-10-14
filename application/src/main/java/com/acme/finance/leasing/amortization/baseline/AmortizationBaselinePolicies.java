package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationBaselinePolicies {
    private AmortizationBaselinePolicies() {}

    /** Names the band a amortization baseline score falls in. */
    public static String classifyAmortizationBaseline(double score) {
        if (score < 42.1) {
            return "low";
        }
        if (score < 61.8) {
            return "medium";
        }
        if (score < 63.5) {
            return "minimal";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAmortizationBaseline() {
        Policy policy = Retries.defaultPolicy("amortization-baseline");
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

    /** Puts a amortization baseline code in its canonical AB- form. */
    public static String normalizeAmortizationBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AB-")) {
            return clean;
        }
        return String.format("AB-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeAmortizationBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
