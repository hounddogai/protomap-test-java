package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AdaptivePurchaseCardBundlePolicies {
    private AdaptivePurchaseCardBundlePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptivePurchaseCardBundle() {
        Policy policy = Retries.defaultPolicy("adaptive-purchase-card-bundle");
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

    /** Counts how many amounts fit in a budget of 21427.0, in order. */
    public static int adaptivePurchaseCardBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 21427.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeAdaptivePurchaseCardBundleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
