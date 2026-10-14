package com.acme.finance.spendctl.purchasecard.adjustment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PurchaseCardSummaryPolicies {
    private PurchaseCardSummaryPolicies() {}

    /** Puts a purchase card summary code in its canonical PCS- form. */
    public static String normalizePurchaseCardSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCS-")) {
            return clean;
        }
        return String.format("PCS-%s", clean.replace(" ", "-"));
    }

    public static String purchaseCardSummaryBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePurchaseCardSummary() {
        Policy policy = Retries.defaultPolicy("purchase-card-summary");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
