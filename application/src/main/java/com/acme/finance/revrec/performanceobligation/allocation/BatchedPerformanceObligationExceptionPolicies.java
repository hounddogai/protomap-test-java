package com.acme.finance.revrec.performanceobligation.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedPerformanceObligationExceptionPolicies {
    private BatchedPerformanceObligationExceptionPolicies() {}

    public static List<String> mergeBatchedPerformanceObligationExceptionLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a batched performance obligation exception code in its canonical BPOE- form. */
    public static String normalizeBatchedPerformanceObligationExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BPOE-")) {
            return clean;
        }
        return String.format("BPOE-%s", clean.replace(" ", "-"));
    }
}
