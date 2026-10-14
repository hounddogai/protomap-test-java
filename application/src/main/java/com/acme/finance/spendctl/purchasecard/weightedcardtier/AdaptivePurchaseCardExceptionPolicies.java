package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptivePurchaseCardExceptionPolicies {
    private AdaptivePurchaseCardExceptionPolicies() {}

    public static String adaptivePurchaseCardExceptionBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a adaptive purchase card exception code in its canonical APCE- form. */
    public static String normalizeAdaptivePurchaseCardExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("APCE-")) {
            return clean;
        }
        return String.format("APCE-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeAdaptivePurchaseCardExceptionLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptivePurchaseCardException() {
        Policy policy = Retries.defaultPolicy("adaptive-purchase-card-exception");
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
