package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class PendingTemplateOverridePolicies {
    private PendingTemplateOverridePolicies() {}

    /** Names the band a pending template override score falls in. */
    public static String classifyPendingTemplateOverride(double score) {
        if (score < 57.4) {
            return "critical";
        }
        if (score < 76.2) {
            return "ok";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingTemplateOverride() {
        Policy policy = Retries.defaultPolicy("pending-template-override");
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

    /** Counts how many amounts fit in a budget of 38409.0, in order. */
    public static int pendingTemplateOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 38409.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a pending template override code in its canonical PTO- form. */
    public static String normalizePendingTemplateOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PTO-")) {
            return clean;
        }
        return String.format("PTO-%s", clean.replace(" ", "-"));
    }
}
