package com.acme.finance.taxops.taxlot.batch;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DefaultTaxLotVariancePolicies {
    private DefaultTaxLotVariancePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultTaxLotVariance() {
        Policy policy = Retries.defaultPolicy("default-tax-lot-variance");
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

    public static double defaultTaxLotVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.76;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a default tax lot variance code in its canonical DTLV- form. */
    public static String normalizeDefaultTaxLotVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DTLV-")) {
            return clean;
        }
        return String.format("DTLV-%s", clean.replace(" ", "-"));
    }
}
