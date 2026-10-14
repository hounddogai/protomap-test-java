package com.acme.finance.taxops.taxlot.tier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TaxLotTierPolicies {
    private TaxLotTierPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxLotTier() {
        Policy policy = Retries.defaultPolicy("tax-lot-tier");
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

    /** Counts how many amounts fit in a budget of 1299.0, in order. */
    public static int taxLotTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 1299.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a tax lot tier score falls in. */
    public static String classifyTaxLotTier(double score) {
        if (score < 61.1) {
            return "watch";
        }
        if (score < 86.3) {
            return "high";
        }
        if (score < 92.8) {
            return "minimal";
        }
        return "critical";
    }

    public static List<String> mergeTaxLotTierLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
