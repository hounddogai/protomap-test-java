package com.acme.finance.taxops.filing.claim;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class FilingBundlePolicies {
    private FilingBundlePolicies() {}

    /** Puts a filing bundle code in its canonical FB- form. */
    public static String normalizeFilingBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FB-")) {
            return clean;
        }
        return String.format("FB-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFilingBundle() {
        Policy policy = Retries.defaultPolicy("filing-bundle");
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
