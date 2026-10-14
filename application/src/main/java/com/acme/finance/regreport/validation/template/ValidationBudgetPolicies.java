package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ValidationBudgetPolicies {
    private ValidationBudgetPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeValidationBudget() {
        Policy policy = Retries.defaultPolicy("validation-budget");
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

    /** Puts a validation budget code in its canonical VB- form. */
    public static String normalizeValidationBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VB-")) {
            return clean;
        }
        return String.format("VB-%s", clean.replace(" ", "-"));
    }
}
