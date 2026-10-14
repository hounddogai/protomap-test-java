package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class LenientStandalonePriceSlotPolicies {
    private LenientStandalonePriceSlotPolicies() {}

    public static double lenientStandalonePriceSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.41;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a lenient standalone price slot code in its canonical LSPS- form. */
    public static String normalizeLenientStandalonePriceSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LSPS-")) {
            return clean;
        }
        return String.format("LSPS-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientStandalonePriceSlot() {
        Policy policy = Retries.defaultPolicy("lenient-standalone-price-slot");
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
