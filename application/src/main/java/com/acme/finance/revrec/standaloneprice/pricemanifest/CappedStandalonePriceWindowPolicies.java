package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CappedStandalonePriceWindowPolicies {
    private CappedStandalonePriceWindowPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedStandalonePriceWindow() {
        Policy policy = Retries.defaultPolicy("capped-standalone-price-window");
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

    /** Puts a capped standalone price window code in its canonical CSPW- form. */
    public static String normalizeCappedStandalonePriceWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CSPW-")) {
            return clean;
        }
        return String.format("CSPW-%s", clean.replace(" ", "-"));
    }
}
