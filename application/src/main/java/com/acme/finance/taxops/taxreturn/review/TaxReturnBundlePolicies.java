package com.acme.finance.taxops.taxreturn.review;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class TaxReturnBundlePolicies {
    private TaxReturnBundlePolicies() {}

    /** Puts a tax return bundle code in its canonical TRB- form. */
    public static String normalizeTaxReturnBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TRB-")) {
            return clean;
        }
        return String.format("TRB-%s", clean.replace(" ", "-"));
    }

    public static String taxReturnBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxReturnBundle() {
        Policy policy = Retries.defaultPolicy("tax-return-bundle");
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

    /** Counts how many amounts fit in a budget of 56367.0, in order. */
    public static int taxReturnBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 56367.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
