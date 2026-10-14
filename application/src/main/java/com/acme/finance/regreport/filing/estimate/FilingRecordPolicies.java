package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class FilingRecordPolicies {
    private FilingRecordPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFilingRecord() {
        Policy policy = Retries.defaultPolicy("filing-record");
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

    /** Puts a filing record code in its canonical FR- form. */
    public static String normalizeFilingRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FR-")) {
            return clean;
        }
        return String.format("FR-%s", clean.replace(" ", "-"));
    }

    public static String filingRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int filingRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
