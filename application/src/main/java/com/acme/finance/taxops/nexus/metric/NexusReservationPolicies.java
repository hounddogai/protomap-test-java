package com.acme.finance.taxops.nexus.metric;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class NexusReservationPolicies {
    private NexusReservationPolicies() {}

    /** Counts how many amounts fit in a budget of 8946.0, in order. */
    public static int nexusReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 8946.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a nexus reservation code in its canonical NR- form. */
    public static String normalizeNexusReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NR-")) {
            return clean;
        }
        return String.format("NR-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeNexusReservation() {
        Policy policy = Retries.defaultPolicy("nexus-reservation");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
