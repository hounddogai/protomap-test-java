package com.acme.finance.taxops.provision.window;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class LenientProvisionWindowPolicies {
    private LenientProvisionWindowPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientProvisionWindow() {
        Policy policy = Retries.defaultPolicy("lenient-provision-window");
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

    public static String lenientProvisionWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int lenientProvisionWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 47837.0, in order. */
    public static int lenientProvisionWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 47837.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
