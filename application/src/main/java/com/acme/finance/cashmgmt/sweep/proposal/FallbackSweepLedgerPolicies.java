package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class FallbackSweepLedgerPolicies {
    private FallbackSweepLedgerPolicies() {}

    /** Puts a fallback sweep ledger code in its canonical FSL- form. */
    public static String normalizeFallbackSweepLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FSL-")) {
            return clean;
        }
        return String.format("FSL-%s", clean.replace(" ", "-"));
    }

    public static String fallbackSweepLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int fallbackSweepLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackSweepLedger() {
        Policy policy = Retries.defaultPolicy("fallback-sweep-ledger");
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
}
