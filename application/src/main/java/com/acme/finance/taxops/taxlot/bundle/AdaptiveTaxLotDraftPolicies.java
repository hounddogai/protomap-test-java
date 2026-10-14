package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class AdaptiveTaxLotDraftPolicies {
    private AdaptiveTaxLotDraftPolicies() {}

    public static String adaptiveTaxLotDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a adaptive tax lot draft code in its canonical ATLD- form. */
    public static String normalizeAdaptiveTaxLotDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ATLD-")) {
            return clean;
        }
        return String.format("ATLD-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveTaxLotDraft() {
        Policy policy = Retries.defaultPolicy("adaptive-tax-lot-draft");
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

    /** Counts how many amounts fit in a budget of 69482.0, in order. */
    public static int adaptiveTaxLotDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 69482.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
