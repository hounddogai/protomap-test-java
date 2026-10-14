package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LegacyRightOfUsePreferencePolicies {
    private LegacyRightOfUsePreferencePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyRightOfUsePreference() {
        Policy policy = Retries.defaultPolicy("legacy-right-of-use-preference");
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

    public static int legacyRightOfUsePreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Puts a legacy right of use preference code in its canonical LROUP- form. */
    public static String normalizeLegacyRightOfUsePreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LROUP-")) {
            return clean;
        }
        return String.format("LROUP-%s", clean.replace(" ", "-"));
    }

    public static String legacyRightOfUsePreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
