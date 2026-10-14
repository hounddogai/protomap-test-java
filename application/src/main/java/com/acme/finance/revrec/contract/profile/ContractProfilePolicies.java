package com.acme.finance.revrec.contract.profile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ContractProfilePolicies {
    private ContractProfilePolicies() {}

    /** Names the band a contract profile score falls in. */
    public static String classifyContractProfile(double score) {
        if (score < 57.7) {
            return "ok";
        }
        if (score < 60.3) {
            return "elevated";
        }
        return "minimal";
    }

    public static double contractProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.58;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a contract profile code in its canonical CP- form. */
    public static String normalizeContractProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CP-")) {
            return clean;
        }
        return String.format("CP-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 29800.0, in order. */
    public static int contractProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 29800.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
