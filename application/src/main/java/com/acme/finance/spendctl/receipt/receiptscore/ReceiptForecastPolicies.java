package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ReceiptForecastPolicies {
    private ReceiptForecastPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReceiptForecast() {
        Policy policy = Retries.defaultPolicy("receipt-forecast");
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

    /** Counts how many amounts fit in a budget of 57995.0, in order. */
    public static int receiptForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 57995.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
