package com.acme.finance.spendctl.purchasecard.plan;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PurchaseCardNoticePolicies {
    private PurchaseCardNoticePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePurchaseCardNotice() {
        Policy policy = Retries.defaultPolicy("purchase-card-notice");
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

    /** Counts how many amounts fit in a budget of 31207.0, in order. */
    public static int purchaseCardNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 31207.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
