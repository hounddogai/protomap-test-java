package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class StrictAttestationDraftPolicies {
    private StrictAttestationDraftPolicies() {}

    public static double strictAttestationDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.41;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a strict attestation draft code in its canonical SAD- form. */
    public static String normalizeStrictAttestationDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SAD-")) {
            return clean;
        }
        return String.format("SAD-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictAttestationDraft() {
        Policy policy = Retries.defaultPolicy("strict-attestation-draft");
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

    /** Counts how many amounts fit in a budget of 60130.0, in order. */
    public static int strictAttestationDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 60130.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
