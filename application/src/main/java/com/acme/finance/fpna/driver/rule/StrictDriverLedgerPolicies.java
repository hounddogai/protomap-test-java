package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StrictDriverLedgerPolicies {
    private StrictDriverLedgerPolicies() {}

    public static double strictDriverLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.99;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 11906.0, in order. */
    public static int strictDriverLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 11906.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a strict driver ledger score falls in. */
    public static String classifyStrictDriverLedger(double score) {
        if (score < 58.1) {
            return "low";
        }
        if (score < 60.3) {
            return "ok";
        }
        return "minimal";
    }

    public static List<String> mergeStrictDriverLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
