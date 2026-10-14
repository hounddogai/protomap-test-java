package com.acme.finance.investor.commitment.allocation;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CommitmentAllocationPolicies {
    private CommitmentAllocationPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCommitmentAllocation() {
        Policy policy = Retries.defaultPolicy("commitment-allocation");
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

    /** Puts a commitment allocation code in its canonical CA- form. */
    public static String normalizeCommitmentAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CA-")) {
            return clean;
        }
        return String.format("CA-%s", clean.replace(" ", "-"));
    }
}
