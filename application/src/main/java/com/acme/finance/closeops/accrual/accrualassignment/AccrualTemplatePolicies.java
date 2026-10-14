package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AccrualTemplatePolicies {
    private AccrualTemplatePolicies() {}

    public static int accrualTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAccrualTemplate() {
        Policy policy = Retries.defaultPolicy("accrual-template");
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

    /** Puts a accrual template code in its canonical AT- form. */
    public static String normalizeAccrualTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AT-")) {
            return clean;
        }
        return String.format("AT-%s", clean.replace(" ", "-"));
    }
}
