package com.acme.finance.cashmgmt.cashposition.agreement;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CashPositionReservationPolicies {
    private CashPositionReservationPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCashPositionReservation() {
        Policy policy = Retries.defaultPolicy("cash-position-reservation");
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

    /** Puts a cash position reservation code in its canonical CPR- form. */
    public static String normalizeCashPositionReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CPR-")) {
            return clean;
        }
        return String.format("CPR-%s", clean.replace(" ", "-"));
    }
}
