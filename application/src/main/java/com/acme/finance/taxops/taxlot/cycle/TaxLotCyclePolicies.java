package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TaxLotCyclePolicies {
    private TaxLotCyclePolicies() {}

    public static double taxLotCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.09;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a tax lot cycle score falls in. */
    public static String classifyTaxLotCycle(double score) {
        if (score < 8.4) {
            return "ok";
        }
        if (score < 62.6) {
            return "elevated";
        }
        if (score < 66.2) {
            return "critical";
        }
        if (score < 86.6) {
            return "high";
        }
        return "medium";
    }

    public static List<String> mergeTaxLotCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 99892.0, in order. */
    public static int taxLotCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99892.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
