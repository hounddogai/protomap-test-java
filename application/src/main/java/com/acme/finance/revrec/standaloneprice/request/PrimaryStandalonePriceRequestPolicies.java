package com.acme.finance.revrec.standaloneprice.request;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PrimaryStandalonePriceRequestPolicies {
    private PrimaryStandalonePriceRequestPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryStandalonePriceRequest() {
        Policy policy = Retries.defaultPolicy("primary-standalone-price-request");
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

    /** Counts how many amounts fit in a budget of 76227.0, in order. */
    public static int primaryStandalonePriceRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 76227.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
