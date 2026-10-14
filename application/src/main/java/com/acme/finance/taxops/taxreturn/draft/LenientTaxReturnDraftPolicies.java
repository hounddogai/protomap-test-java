package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class LenientTaxReturnDraftPolicies {
    private LenientTaxReturnDraftPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientTaxReturnDraft() {
        Policy policy = Retries.defaultPolicy("lenient-tax-return-draft");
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

    public static double lenientTaxReturnDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.82;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a lenient tax return draft code in its canonical LTRD- form. */
    public static String normalizeLenientTaxReturnDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LTRD-")) {
            return clean;
        }
        return String.format("LTRD-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 94106.0, in order. */
    public static int lenientTaxReturnDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 94106.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
