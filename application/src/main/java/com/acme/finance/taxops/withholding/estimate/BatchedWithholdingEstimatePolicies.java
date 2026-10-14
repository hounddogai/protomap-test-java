package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class BatchedWithholdingEstimatePolicies {
    private BatchedWithholdingEstimatePolicies() {}

    /** Puts a batched withholding estimate code in its canonical BWE- form. */
    public static String normalizeBatchedWithholdingEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BWE-")) {
            return clean;
        }
        return String.format("BWE-%s", clean.replace(" ", "-"));
    }

    public static String batchedWithholdingEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a batched withholding estimate score falls in. */
    public static String classifyBatchedWithholdingEstimate(double score) {
        if (score < 16.9) {
            return "ok";
        }
        if (score < 29.6) {
            return "critical";
        }
        return "elevated";
    }
}
