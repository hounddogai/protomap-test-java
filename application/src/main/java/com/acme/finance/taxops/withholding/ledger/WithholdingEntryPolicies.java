package com.acme.finance.taxops.withholding.ledger;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class WithholdingEntryPolicies {
    private WithholdingEntryPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWithholdingEntry() {
        Policy policy = Retries.defaultPolicy("withholding-entry");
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

    /** Puts a withholding entry code in its canonical WE- form. */
    public static String normalizeWithholdingEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WE-")) {
            return clean;
        }
        return String.format("WE-%s", clean.replace(" ", "-"));
    }
}
