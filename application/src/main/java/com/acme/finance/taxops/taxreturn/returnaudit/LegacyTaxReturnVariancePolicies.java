package com.acme.finance.taxops.taxreturn.returnaudit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyTaxReturnVariancePolicies {
    private LegacyTaxReturnVariancePolicies() {}

    public static List<String> mergeLegacyTaxReturnVarianceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a legacy tax return variance code in its canonical LTRV- form. */
    public static String normalizeLegacyTaxReturnVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LTRV-")) {
            return clean;
        }
        return String.format("LTRV-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 40827.0, in order. */
    public static int legacyTaxReturnVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 40827.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyTaxReturnVariance() {
        Policy policy = Retries.defaultPolicy("legacy-tax-return-variance");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
