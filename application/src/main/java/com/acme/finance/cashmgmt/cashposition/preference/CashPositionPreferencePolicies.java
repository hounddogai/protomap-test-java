package com.acme.finance.cashmgmt.cashposition.preference;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CashPositionPreferencePolicies {
    private CashPositionPreferencePolicies() {}

    public static double cashPositionPreferenceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.13;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCashPositionPreference() {
        Policy policy = Retries.defaultPolicy("cash-position-preference");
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

    /** Puts a cash position preference code in its canonical CPP- form. */
    public static String normalizeCashPositionPreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CPP-")) {
            return clean;
        }
        return String.format("CPP-%s", clean.replace(" ", "-"));
    }
}
