package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class TieredPurchaseCardExceptionPolicies {
    private TieredPurchaseCardExceptionPolicies() {}

    public static double tieredPurchaseCardExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.95;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a tiered purchase card exception code in its canonical TPCE- form. */
    public static String normalizeTieredPurchaseCardExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TPCE-")) {
            return clean;
        }
        return String.format("TPCE-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredPurchaseCardException() {
        Policy policy = Retries.defaultPolicy("tiered-purchase-card-exception");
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
}
