package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ReceiptVariancePolicies {
    private ReceiptVariancePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReceiptVariance() {
        Policy policy = Retries.defaultPolicy("receipt-variance");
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

    /** Names the band a receipt variance score falls in. */
    public static String classifyReceiptVariance(double score) {
        if (score < 19.9) {
            return "watch";
        }
        if (score < 39.2) {
            return "critical";
        }
        if (score < 74.5) {
            return "ok";
        }
        return "minimal";
    }

    /** Puts a receipt variance code in its canonical RV- form. */
    public static String normalizeReceiptVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RV-")) {
            return clean;
        }
        return String.format("RV-%s", clean.replace(" ", "-"));
    }

    public static int receiptVarianceSpan(int start, int end) {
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
