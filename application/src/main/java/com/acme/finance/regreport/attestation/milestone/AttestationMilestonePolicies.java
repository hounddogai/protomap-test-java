package com.acme.finance.regreport.attestation.milestone;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class AttestationMilestonePolicies {
    private AttestationMilestonePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAttestationMilestone() {
        Policy policy = Retries.defaultPolicy("attestation-milestone");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static String attestationMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a attestation milestone code in its canonical AM- form. */
    public static String normalizeAttestationMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AM-")) {
            return clean;
        }
        return String.format("AM-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 56497.0, in order. */
    public static int attestationMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 56497.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
