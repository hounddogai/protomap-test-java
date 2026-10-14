package com.acme.finance.fpna.planversion.proposal;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PlanVersionProposalPolicies {
    private PlanVersionProposalPolicies() {}

    /** Puts a plan version proposal code in its canonical PVP- form. */
    public static String normalizePlanVersionProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVP-")) {
            return clean;
        }
        return String.format("PVP-%s", clean.replace(" ", "-"));
    }

    public static int planVersionProposalSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static double planVersionProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.91;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePlanVersionProposal() {
        Policy policy = Retries.defaultPolicy("plan-version-proposal");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
