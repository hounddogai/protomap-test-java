package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AttestationLedgerPolicies {
    private AttestationLedgerPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAttestationLedger() {
        Policy policy = Retries.defaultPolicy("attestation-ledger");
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

    /** Puts a attestation ledger code in its canonical AL- form. */
    public static String normalizeAttestationLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AL-")) {
            return clean;
        }
        return String.format("AL-%s", clean.replace(" ", "-"));
    }

    public static String attestationLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
