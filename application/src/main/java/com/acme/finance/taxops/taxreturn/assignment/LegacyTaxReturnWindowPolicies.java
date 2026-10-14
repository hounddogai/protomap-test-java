package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LegacyTaxReturnWindowPolicies {
    private LegacyTaxReturnWindowPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyTaxReturnWindow() {
        Policy policy = Retries.defaultPolicy("legacy-tax-return-window");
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

    /** Puts a legacy tax return window code in its canonical LTRW- form. */
    public static String normalizeLegacyTaxReturnWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LTRW-")) {
            return clean;
        }
        return String.format("LTRW-%s", clean.replace(" ", "-"));
    }
}
