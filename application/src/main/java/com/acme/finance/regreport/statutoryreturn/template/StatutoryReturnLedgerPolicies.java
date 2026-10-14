package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnLedgerPolicies {
    private StatutoryReturnLedgerPolicies() {}

    /** Counts how many amounts fit in a budget of 27845.0, in order. */
    public static int statutoryReturnLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 27845.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a statutory return ledger code in its canonical SRL- form. */
    public static String normalizeStatutoryReturnLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRL-")) {
            return clean;
        }
        return String.format("SRL-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStatutoryReturnLedger() {
        Policy policy = Retries.defaultPolicy("statutory-return-ledger");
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

    public static String statutoryReturnLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
