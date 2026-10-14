package com.acme.finance.leasing.paymentschedule.agreement;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DefaultPaymentScheduleBudgetPolicies {
    private DefaultPaymentScheduleBudgetPolicies() {}

    /** Puts a default payment schedule budget code in its canonical DPSB- form. */
    public static String normalizeDefaultPaymentScheduleBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DPSB-")) {
            return clean;
        }
        return String.format("DPSB-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultPaymentScheduleBudget() {
        Policy policy = Retries.defaultPolicy("default-payment-schedule-budget");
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
}
