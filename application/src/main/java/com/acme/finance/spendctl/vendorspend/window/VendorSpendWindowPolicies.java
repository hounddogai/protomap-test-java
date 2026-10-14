package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class VendorSpendWindowPolicies {
    private VendorSpendWindowPolicies() {}

    /** Puts a vendor spend window code in its canonical VSW- form. */
    public static String normalizeVendorSpendWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VSW-")) {
            return clean;
        }
        return String.format("VSW-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeVendorSpendWindow() {
        Policy policy = Retries.defaultPolicy("vendor-spend-window");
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

    /** Names the band a vendor spend window score falls in. */
    public static String classifyVendorSpendWindow(double score) {
        if (score < 9.2) {
            return "watch";
        }
        if (score < 17.3) {
            return "ok";
        }
        return "critical";
    }
}
