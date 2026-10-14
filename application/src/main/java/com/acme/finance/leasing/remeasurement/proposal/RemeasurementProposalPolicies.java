package com.acme.finance.leasing.remeasurement.proposal;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RemeasurementProposalPolicies {
    private RemeasurementProposalPolicies() {}

    public static int remeasurementProposalSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRemeasurementProposal() {
        Policy policy = Retries.defaultPolicy("remeasurement-proposal");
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

    /** Puts a remeasurement proposal code in its canonical RP- form. */
    public static String normalizeRemeasurementProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RP-")) {
            return clean;
        }
        return String.format("RP-%s", clean.replace(" ", "-"));
    }
}
