package com.acme.finance.fpna.scenario.notice;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ScenarioProposalPolicies {
    private ScenarioProposalPolicies() {}

    /** Puts a scenario proposal code in its canonical SP- form. */
    public static String normalizeScenarioProposalCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SP-")) {
            return clean;
        }
        return String.format("SP-%s", clean.replace(" ", "-"));
    }

    public static double scenarioProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.5;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a scenario proposal score falls in. */
    public static String classifyScenarioProposal(double score) {
        if (score < 7.7) {
            return "medium";
        }
        if (score < 9.6) {
            return "elevated";
        }
        return "watch";
    }

    /** Counts how many amounts fit in a budget of 41369.0, in order. */
    public static int scenarioProposalBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 41369.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
