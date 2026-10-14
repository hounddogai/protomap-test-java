package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class StrictSweepProposalPolicies {
    private StrictSweepProposalPolicies() {}

    public static String strictSweepProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a strict sweep proposal code in its canonical SSP- form. */
    public static String normalizeStrictSweepProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SSP-")) {
            return clean;
        }
        return String.format("SSP-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictSweepProposal() {
        Policy policy = Retries.defaultPolicy("strict-sweep-proposal");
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
}
