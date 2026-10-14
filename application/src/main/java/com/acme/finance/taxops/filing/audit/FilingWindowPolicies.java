package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class FilingWindowPolicies {
    private FilingWindowPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFilingWindow() {
        Policy policy = Retries.defaultPolicy("filing-window");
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

    public static int filingWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a filing window code in its canonical FW- form. */
    public static String normalizeFilingWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FW-")) {
            return clean;
        }
        return String.format("FW-%s", clean.replace(" ", "-"));
    }

    public static String filingWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
