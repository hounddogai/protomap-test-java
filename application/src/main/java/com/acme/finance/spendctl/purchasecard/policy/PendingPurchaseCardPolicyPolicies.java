package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class PendingPurchaseCardPolicyPolicies {
    private PendingPurchaseCardPolicyPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingPurchaseCardPolicy() {
        Policy policy = Retries.defaultPolicy("pending-purchase-card-policy");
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

    /** Counts how many amounts fit in a budget of 59924.0, in order. */
    public static int pendingPurchaseCardPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 59924.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a pending purchase card policy code in its canonical PPCP- form. */
    public static String normalizePendingPurchaseCardPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PPCP-")) {
            return clean;
        }
        return String.format("PPCP-%s", clean.replace(" ", "-"));
    }

    public static int pendingPurchaseCardPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
