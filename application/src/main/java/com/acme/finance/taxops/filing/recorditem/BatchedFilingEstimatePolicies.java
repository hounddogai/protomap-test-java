package com.acme.finance.taxops.filing.recorditem;

import java.util.Locale;

public final class BatchedFilingEstimatePolicies {
    private BatchedFilingEstimatePolicies() {}

    public static int batchedFilingEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Puts a batched filing estimate code in its canonical BFE- form. */
    public static String normalizeBatchedFilingEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BFE-")) {
            return clean;
        }
        return String.format("BFE-%s", clean.replace(" ", "-"));
    }
}
