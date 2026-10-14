package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ApprovalChainSummaryPolicies {
    private ApprovalChainSummaryPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeApprovalChainSummary() {
        Policy policy = Retries.defaultPolicy("approval-chain-summary");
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

    public static double approvalChainSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.82;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a approval chain summary code in its canonical ACS- form. */
    public static String normalizeApprovalChainSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACS-")) {
            return clean;
        }
        return String.format("ACS-%s", clean.replace(" ", "-"));
    }
}
