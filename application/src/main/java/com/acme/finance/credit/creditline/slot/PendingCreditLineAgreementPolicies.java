package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PendingCreditLineAgreementPolicies {
    private PendingCreditLineAgreementPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingCreditLineAgreement() {
        Policy policy = Retries.defaultPolicy("pending-credit-line-agreement");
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

    /** Counts how many amounts fit in a budget of 70321.0, in order. */
    public static int pendingCreditLineAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 70321.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
