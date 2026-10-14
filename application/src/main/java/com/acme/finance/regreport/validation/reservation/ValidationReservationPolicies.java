package com.acme.finance.regreport.validation.reservation;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ValidationReservationPolicies {
    private ValidationReservationPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeValidationReservation() {
        Policy policy = Retries.defaultPolicy("validation-reservation");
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

    /** Puts a validation reservation code in its canonical VR- form. */
    public static String normalizeValidationReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VR-")) {
            return clean;
        }
        return String.format("VR-%s", clean.replace(" ", "-"));
    }

    public static double validationReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.65;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 18969.0, in order. */
    public static int validationReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 18969.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
