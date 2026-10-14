package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class LegacyTaxReturnRecordPolicies {
    private LegacyTaxReturnRecordPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLegacyTaxReturnRecord() {
        Policy policy = Retries.defaultPolicy("legacy-tax-return-record");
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

    /** Puts a legacy tax return record code in its canonical LTRR- form. */
    public static String normalizeLegacyTaxReturnRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LTRR-")) {
            return clean;
        }
        return String.format("LTRR-%s", clean.replace(" ", "-"));
    }

    public static int legacyTaxReturnRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 77499.0, in order. */
    public static int legacyTaxReturnRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 77499.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
