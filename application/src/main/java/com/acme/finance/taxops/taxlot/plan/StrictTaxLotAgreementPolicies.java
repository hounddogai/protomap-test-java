package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class StrictTaxLotAgreementPolicies {
    private StrictTaxLotAgreementPolicies() {}

    /** Puts a strict tax lot agreement code in its canonical STLA- form. */
    public static String normalizeStrictTaxLotAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("STLA-")) {
            return clean;
        }
        return String.format("STLA-%s", clean.replace(" ", "-"));
    }

    public static double strictTaxLotAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.41;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictTaxLotAgreement() {
        Policy policy = Retries.defaultPolicy("strict-tax-lot-agreement");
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

    public static String strictTaxLotAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
