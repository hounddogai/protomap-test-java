package com.acme.finance.regreport.attestation.window;

import com.acme.finance.kit.numbers.Numbers;

public final class AttestationPolicyPolicies {
    private AttestationPolicyPolicies() {}

    public static int attestationPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    public static String attestationPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
