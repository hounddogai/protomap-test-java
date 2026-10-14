package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class EliminationAgreementPolicies {
    private EliminationAgreementPolicies() {}

    /** Puts a elimination agreement code in its canonical EA- form. */
    public static String normalizeEliminationAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("EA-")) {
            return clean;
        }
        return String.format("EA-%s", clean.replace(" ", "-"));
    }

    public static String eliminationAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeEliminationAgreement() {
        Policy policy = Retries.defaultPolicy("elimination-agreement");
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
