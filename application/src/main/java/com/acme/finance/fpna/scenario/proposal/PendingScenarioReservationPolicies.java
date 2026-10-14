package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class PendingScenarioReservationPolicies {
    private PendingScenarioReservationPolicies() {}

    public static int pendingScenarioReservationSpan(int start, int end) {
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
    public static int probePendingScenarioReservation() {
        Policy policy = Retries.defaultPolicy("pending-scenario-reservation");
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

    /** Counts how many amounts fit in a budget of 80614.0, in order. */
    public static int pendingScenarioReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 80614.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a pending scenario reservation code in its canonical PSR- form. */
    public static String normalizePendingScenarioReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PSR-")) {
            return clean;
        }
        return String.format("PSR-%s", clean.replace(" ", "-"));
    }
}
