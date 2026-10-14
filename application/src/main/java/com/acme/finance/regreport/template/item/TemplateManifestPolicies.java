package com.acme.finance.regreport.template.item;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class TemplateManifestPolicies {
    private TemplateManifestPolicies() {}

    public static double templateManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.24;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTemplateManifest() {
        Policy policy = Retries.defaultPolicy("template-manifest");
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

    /** Puts a template manifest code in its canonical TM- form. */
    public static String normalizeTemplateManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TM-")) {
            return clean;
        }
        return String.format("TM-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 72151.0, in order. */
    public static int templateManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 72151.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
