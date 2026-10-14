package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledTaxReturnReviewPolicies {
    private ScheduledTaxReturnReviewPolicies() {}

    public static List<String> mergeScheduledTaxReturnReviewLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledTaxReturnReview() {
        Policy policy = Retries.defaultPolicy("scheduled-tax-return-review");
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

    /** Puts a scheduled tax return review code in its canonical STRR- form. */
    public static String normalizeScheduledTaxReturnReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("STRR-")) {
            return clean;
        }
        return String.format("STRR-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 66565.0, in order. */
    public static int scheduledTaxReturnReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 66565.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
