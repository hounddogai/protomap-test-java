package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class PlanVersionDraftPolicies {
    private PlanVersionDraftPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePlanVersionDraft() {
        Policy policy = Retries.defaultPolicy("plan-version-draft");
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

    /** Puts a plan version draft code in its canonical PVD- form. */
    public static String normalizePlanVersionDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVD-")) {
            return clean;
        }
        return String.format("PVD-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 51426.0, in order. */
    public static int planVersionDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 51426.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
