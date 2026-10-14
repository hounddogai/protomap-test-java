package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class DefaultTemplateAdjustmentPolicies {
    private DefaultTemplateAdjustmentPolicies() {}

    /** Counts how many amounts fit in a budget of 54384.0, in order. */
    public static int defaultTemplateAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54384.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a default template adjustment code in its canonical DTA- form. */
    public static String normalizeDefaultTemplateAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DTA-")) {
            return clean;
        }
        return String.format("DTA-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultTemplateAdjustment() {
        Policy policy = Retries.defaultPolicy("default-template-adjustment");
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
