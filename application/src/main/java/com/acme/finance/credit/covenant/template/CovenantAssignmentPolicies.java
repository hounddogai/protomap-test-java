package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class CovenantAssignmentPolicies {
    private CovenantAssignmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCovenantAssignment() {
        Policy policy = Retries.defaultPolicy("covenant-assignment");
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

    public static double covenantAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.29;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a covenant assignment code in its canonical CA- form. */
    public static String normalizeCovenantAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CA-")) {
            return clean;
        }
        return String.format("CA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 99835.0, in order. */
    public static int covenantAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99835.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
