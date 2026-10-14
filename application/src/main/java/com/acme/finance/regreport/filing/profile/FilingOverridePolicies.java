package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class FilingOverridePolicies {
    private FilingOverridePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFilingOverride() {
        Policy policy = Retries.defaultPolicy("filing-override");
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

    public static int filingOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a filing override code in its canonical FO- form. */
    public static String normalizeFilingOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FO-")) {
            return clean;
        }
        return String.format("FO-%s", clean.replace(" ", "-"));
    }
}
