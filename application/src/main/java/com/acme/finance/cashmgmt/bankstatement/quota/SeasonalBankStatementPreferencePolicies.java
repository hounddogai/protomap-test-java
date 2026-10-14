package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class SeasonalBankStatementPreferencePolicies {
    private SeasonalBankStatementPreferencePolicies() {}

    /** Counts how many amounts fit in a budget of 90072.0, in order. */
    public static int seasonalBankStatementPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 90072.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int seasonalBankStatementPreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalBankStatementPreference() {
        Policy policy = Retries.defaultPolicy("seasonal-bank-statement-preference");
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

    /** Puts a seasonal bank statement preference code in its canonical SBSP- form. */
    public static String normalizeSeasonalBankStatementPreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SBSP-")) {
            return clean;
        }
        return String.format("SBSP-%s", clean.replace(" ", "-"));
    }
}
