package com.acme.finance.spendctl.purchasecard.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardPlanPolicies {
    private PurchaseCardPlanPolicies() {}

    public static List<String> mergePurchaseCardPlanLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePurchaseCardPlan() {
        Policy policy = Retries.defaultPolicy("purchase-card-plan");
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

    /** Names the band a purchase card plan score falls in. */
    public static String classifyPurchaseCardPlan(double score) {
        if (score < 5.1) {
            return "critical";
        }
        if (score < 11.4) {
            return "ok";
        }
        if (score < 40.6) {
            return "minimal";
        }
        if (score < 72.4) {
            return "elevated";
        }
        return "high";
    }

    /** Counts how many amounts fit in a budget of 14025.0, in order. */
    public static int purchaseCardPlanBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 14025.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
