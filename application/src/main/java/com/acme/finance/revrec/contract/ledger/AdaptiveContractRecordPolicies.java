package com.acme.finance.revrec.contract.ledger;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class AdaptiveContractRecordPolicies {
    private AdaptiveContractRecordPolicies() {}

    /** Counts how many amounts fit in a budget of 22066.0, in order. */
    public static int adaptiveContractRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 22066.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a adaptive contract record code in its canonical ACR- form. */
    public static String normalizeAdaptiveContractRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACR-")) {
            return clean;
        }
        return String.format("ACR-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveContractRecord() {
        Policy policy = Retries.defaultPolicy("adaptive-contract-record");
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
}
