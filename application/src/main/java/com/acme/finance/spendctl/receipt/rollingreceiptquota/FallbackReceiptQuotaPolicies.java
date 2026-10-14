package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class FallbackReceiptQuotaPolicies {
    private FallbackReceiptQuotaPolicies() {}

    public static int fallbackReceiptQuotaSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a fallback receipt quota code in its canonical FRQ- form. */
    public static String normalizeFallbackReceiptQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FRQ-")) {
            return clean;
        }
        return String.format("FRQ-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackReceiptQuota() {
        Policy policy = Retries.defaultPolicy("fallback-receipt-quota");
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
}
