package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class PlanVersionLedgerPolicies {
    private PlanVersionLedgerPolicies() {}

    /** Puts a plan version ledger code in its canonical PVL- form. */
    public static String normalizePlanVersionLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVL-")) {
            return clean;
        }
        return String.format("PVL-%s", clean.replace(" ", "-"));
    }

    public static String planVersionLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePlanVersionLedger() {
        Policy policy = Retries.defaultPolicy("plan-version-ledger");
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

    /** Counts how many amounts fit in a budget of 15208.0, in order. */
    public static int planVersionLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 15208.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
