package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class DriverProposalPolicies {
    private DriverProposalPolicies() {}

    /** Puts a driver proposal code in its canonical DP- form. */
    public static String normalizeDriverProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DP-")) {
            return clean;
        }
        return String.format("DP-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDriverProposal() {
        Policy policy = Retries.defaultPolicy("driver-proposal");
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

    /** Counts how many amounts fit in a budget of 11215.0, in order. */
    public static int driverProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 11215.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
