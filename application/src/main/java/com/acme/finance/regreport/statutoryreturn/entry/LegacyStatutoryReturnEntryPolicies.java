package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LegacyStatutoryReturnEntryPolicies {
    private LegacyStatutoryReturnEntryPolicies() {}

    /** Puts a legacy statutory return entry code in its canonical LSRE- form. */
    public static String normalizeLegacyStatutoryReturnEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LSRE-")) {
            return clean;
        }
        return String.format("LSRE-%s", clean.replace(" ", "-"));
    }

    public static double legacyStatutoryReturnEntryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.6;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int legacyStatutoryReturnEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyStatutoryReturnEntry() {
        Policy policy = Retries.defaultPolicy("legacy-statutory-return-entry");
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
