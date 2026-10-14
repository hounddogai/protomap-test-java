package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LenientAmortizationLedgerPolicies {
    private LenientAmortizationLedgerPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientAmortizationLedger() {
        Policy policy = Retries.defaultPolicy("lenient-amortization-ledger");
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

    /** Puts a lenient amortization ledger code in its canonical LAL- form. */
    public static String normalizeLenientAmortizationLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LAL-")) {
            return clean;
        }
        return String.format("LAL-%s", clean.replace(" ", "-"));
    }

    public static double lenientAmortizationLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.34;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
