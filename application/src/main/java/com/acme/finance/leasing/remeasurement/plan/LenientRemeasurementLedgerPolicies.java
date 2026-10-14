package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LenientRemeasurementLedgerPolicies {
    private LenientRemeasurementLedgerPolicies() {}

    /** Puts a lenient remeasurement ledger code in its canonical LRL- form. */
    public static String normalizeLenientRemeasurementLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LRL-")) {
            return clean;
        }
        return String.format("LRL-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientRemeasurementLedger() {
        Policy policy = Retries.defaultPolicy("lenient-remeasurement-ledger");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
