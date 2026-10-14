package com.acme.finance.cashmgmt.bankstatement.claim;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class ScheduledBankStatementClaimPolicies {
    private ScheduledBankStatementClaimPolicies() {}

    /** Counts how many amounts fit in a budget of 85219.0, in order. */
    public static int scheduledBankStatementClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 85219.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a scheduled bank statement claim code in its canonical SBSC- form. */
    public static String normalizeScheduledBankStatementClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SBSC-")) {
            return clean;
        }
        return String.format("SBSC-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledBankStatementClaim() {
        Policy policy = Retries.defaultPolicy("scheduled-bank-statement-claim");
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

    public static double scheduledBankStatementClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.54;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
