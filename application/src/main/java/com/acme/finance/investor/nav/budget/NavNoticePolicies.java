package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class NavNoticePolicies {
    private NavNoticePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeNavNotice() {
        Policy policy = Retries.defaultPolicy("nav-notice");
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

    public static double navNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.13;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a nav notice code in its canonical NN- form. */
    public static String normalizeNavNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NN-")) {
            return clean;
        }
        return String.format("NN-%s", clean.replace(" ", "-"));
    }
}
