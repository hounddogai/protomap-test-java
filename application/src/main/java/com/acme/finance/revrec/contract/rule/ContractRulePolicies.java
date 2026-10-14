package com.acme.finance.revrec.contract.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ContractRulePolicies {
    private ContractRulePolicies() {}

    public static String contractRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static List<String> mergeContractRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a contract rule score falls in. */
    public static String classifyContractRule(double score) {
        if (score < 4.6) {
            return "minimal";
        }
        if (score < 49.7) {
            return "ok";
        }
        if (score < 79.9) {
            return "watch";
        }
        if (score < 82.9) {
            return "high";
        }
        return "medium";
    }
}
