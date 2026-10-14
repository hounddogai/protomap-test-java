package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PrimaryRightOfUseManifestPolicies {
    private PrimaryRightOfUseManifestPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryRightOfUseManifest() {
        Policy policy = Retries.defaultPolicy("primary-right-of-use-manifest");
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

    /** Puts a primary right of use manifest code in its canonical PROUM- form. */
    public static String normalizePrimaryRightOfUseManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PROUM-")) {
            return clean;
        }
        return String.format("PROUM-%s", clean.replace(" ", "-"));
    }

    public static double primaryRightOfUseManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.91;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int primaryRightOfUseManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
