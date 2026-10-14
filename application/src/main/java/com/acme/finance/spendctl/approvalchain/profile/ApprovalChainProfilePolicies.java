package com.acme.finance.spendctl.approvalchain.profile;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainProfilePolicies {
    private ApprovalChainProfilePolicies() {}

    public static String approvalChainProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeApprovalChainProfile() {
        Policy policy = Retries.defaultPolicy("approval-chain-profile");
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

    /** Puts a approval chain profile code in its canonical ACP- form. */
    public static String normalizeApprovalChainProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACP-")) {
            return clean;
        }
        return String.format("ACP-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 67216.0, in order. */
    public static int approvalChainProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 67216.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
