package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class AttestationTargetPolicies {
    private AttestationTargetPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAttestationTarget() {
        Policy policy = Retries.defaultPolicy("attestation-target");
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

    public static double attestationTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.6;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 49104.0, in order. */
    public static int attestationTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 49104.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a attestation target code in its canonical AT- form. */
    public static String normalizeAttestationTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AT-")) {
            return clean;
        }
        return String.format("AT-%s", clean.replace(" ", "-"));
    }
}
