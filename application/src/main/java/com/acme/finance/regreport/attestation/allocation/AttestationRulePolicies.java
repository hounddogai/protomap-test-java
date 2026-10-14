package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AttestationRulePolicies {
    private AttestationRulePolicies() {}

    /** Counts how many amounts fit in a budget of 65987.0, in order. */
    public static int attestationRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 65987.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a attestation rule score falls in. */
    public static String classifyAttestationRule(double score) {
        if (score < 26.3) {
            return "high";
        }
        if (score < 61.4) {
            return "elevated";
        }
        if (score < 69.1) {
            return "medium";
        }
        return "minimal";
    }

    public static String attestationRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static List<String> mergeAttestationRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
