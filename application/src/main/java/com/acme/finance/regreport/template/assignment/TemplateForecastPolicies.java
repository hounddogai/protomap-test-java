package com.acme.finance.regreport.template.assignment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class TemplateForecastPolicies {
    private TemplateForecastPolicies() {}

    /** Puts a template forecast code in its canonical TF- form. */
    public static String normalizeTemplateForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TF-")) {
            return clean;
        }
        return String.format("TF-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTemplateForecast() {
        Policy policy = Retries.defaultPolicy("template-forecast");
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

    /** Counts how many amounts fit in a budget of 31908.0, in order. */
    public static int templateForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 31908.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
