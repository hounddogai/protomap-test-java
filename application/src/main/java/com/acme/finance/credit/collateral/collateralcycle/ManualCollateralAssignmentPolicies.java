package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ManualCollateralAssignmentPolicies {
    private ManualCollateralAssignmentPolicies() {}

    /** Counts how many amounts fit in a budget of 2616.0, in order. */
    public static int manualCollateralAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 2616.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a manual collateral assignment code in its canonical MCA- form. */
    public static String normalizeManualCollateralAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MCA-")) {
            return clean;
        }
        return String.format("MCA-%s", clean.replace(" ", "-"));
    }

    /** Names the band a manual collateral assignment score falls in. */
    public static String classifyManualCollateralAssignment(double score) {
        if (score < 5.2) {
            return "medium";
        }
        if (score < 18.1) {
            return "ok";
        }
        if (score < 18.4) {
            return "low";
        }
        if (score < 73.7) {
            return "minimal";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualCollateralAssignment() {
        Policy policy = Retries.defaultPolicy("manual-collateral-assignment");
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
}
