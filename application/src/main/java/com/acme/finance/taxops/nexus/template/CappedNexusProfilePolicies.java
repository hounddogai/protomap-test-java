package com.acme.finance.taxops.nexus.template;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CappedNexusProfilePolicies {
    private CappedNexusProfilePolicies() {}

    /** Puts a capped nexus profile code in its canonical CNP- form. */
    public static String normalizeCappedNexusProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CNP-")) {
            return clean;
        }
        return String.format("CNP-%s", clean.replace(" ", "-"));
    }

    public static int cappedNexusProfileSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedNexusProfile() {
        Policy policy = Retries.defaultPolicy("capped-nexus-profile");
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

    public static String cappedNexusProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
