package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class FilingEstimatePolicies {
    private FilingEstimatePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFilingEstimate() {
        Policy policy = Retries.defaultPolicy("filing-estimate");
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

    public static String filingEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a filing estimate code in its canonical FE- form. */
    public static String normalizeFilingEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FE-")) {
            return clean;
        }
        return String.format("FE-%s", clean.replace(" ", "-"));
    }

    public static int filingEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
