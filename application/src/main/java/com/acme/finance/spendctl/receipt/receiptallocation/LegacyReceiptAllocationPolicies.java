package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LegacyReceiptAllocationPolicies {
    private LegacyReceiptAllocationPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyReceiptAllocation() {
        Policy policy = Retries.defaultPolicy("legacy-receipt-allocation");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a legacy receipt allocation code in its canonical LRA- form. */
    public static String normalizeLegacyReceiptAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LRA-")) {
            return clean;
        }
        return String.format("LRA-%s", clean.replace(" ", "-"));
    }

    /** Names the band a legacy receipt allocation score falls in. */
    public static String classifyLegacyReceiptAllocation(double score) {
        if (score < 29.1) {
            return "critical";
        }
        if (score < 55.2) {
            return "watch";
        }
        if (score < 77.7) {
            return "high";
        }
        return "minimal";
    }
}
