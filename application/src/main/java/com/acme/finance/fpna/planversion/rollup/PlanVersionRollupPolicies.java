package com.acme.finance.fpna.planversion.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionRollupPolicies {
    private PlanVersionRollupPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePlanVersionRollup() {
        Policy policy = Retries.defaultPolicy("plan-version-rollup");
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

    /** Counts how many amounts fit in a budget of 37128.0, in order. */
    public static int planVersionRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 37128.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a plan version rollup code in its canonical PVR- form. */
    public static String normalizePlanVersionRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVR-")) {
            return clean;
        }
        return String.format("PVR-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergePlanVersionRollupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
