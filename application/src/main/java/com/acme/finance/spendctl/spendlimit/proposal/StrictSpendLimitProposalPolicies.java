package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class StrictSpendLimitProposalPolicies {
    private StrictSpendLimitProposalPolicies() {}

    /** Puts a strict spend limit proposal code in its canonical SSLP- form. */
    public static String normalizeStrictSpendLimitProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SSLP-")) {
            return clean;
        }
        return String.format("SSLP-%s", clean.replace(" ", "-"));
    }

    public static String strictSpendLimitProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictSpendLimitProposal() {
        Policy policy = Retries.defaultPolicy("strict-spend-limit-proposal");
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
}
