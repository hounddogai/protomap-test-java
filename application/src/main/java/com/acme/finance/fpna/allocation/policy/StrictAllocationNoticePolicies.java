package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class StrictAllocationNoticePolicies {
    private StrictAllocationNoticePolicies() {}

    /** Puts a strict allocation notice code in its canonical SAN- form. */
    public static String normalizeStrictAllocationNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SAN-")) {
            return clean;
        }
        return String.format("SAN-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictAllocationNotice() {
        Policy policy = Retries.defaultPolicy("strict-allocation-notice");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
