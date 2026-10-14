package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualFilingMetricPolicies {
    private ManualFilingMetricPolicies() {}

    public static List<String> mergeManualFilingMetricLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualFilingMetric() {
        Policy policy = Retries.defaultPolicy("manual-filing-metric");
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

    /** Puts a manual filing metric code in its canonical MFM- form. */
    public static String normalizeManualFilingMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MFM-")) {
            return clean;
        }
        return String.format("MFM-%s", clean.replace(" ", "-"));
    }
}
