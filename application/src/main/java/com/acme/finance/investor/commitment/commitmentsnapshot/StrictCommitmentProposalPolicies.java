package com.acme.finance.investor.commitment.commitmentsnapshot;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class StrictCommitmentProposalPolicies {
    private StrictCommitmentProposalPolicies() {}

    /** Puts a strict commitment proposal code in its canonical SCP- form. */
    public static String normalizeStrictCommitmentProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SCP-")) {
            return clean;
        }
        return String.format("SCP-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictCommitmentProposal() {
        Policy policy = Retries.defaultPolicy("strict-commitment-proposal");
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
