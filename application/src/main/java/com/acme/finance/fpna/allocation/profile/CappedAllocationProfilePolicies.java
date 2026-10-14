package com.acme.finance.fpna.allocation.profile;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class CappedAllocationProfilePolicies {
    private CappedAllocationProfilePolicies() {}

    /** Counts how many amounts fit in a budget of 45211.0, in order. */
    public static int cappedAllocationProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 45211.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a capped allocation profile code in its canonical CAP- form. */
    public static String normalizeCappedAllocationProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CAP-")) {
            return clean;
        }
        return String.format("CAP-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedAllocationProfile() {
        Policy policy = Retries.defaultPolicy("capped-allocation-profile");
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
