package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FundBaselinePolicies {
    private FundBaselinePolicies() {}

    /** Names the band a fund baseline score falls in. */
    public static String classifyFundBaseline(double score) {
        if (score < 5.9) {
            return "minimal";
        }
        if (score < 12.4) {
            return "watch";
        }
        if (score < 26.2) {
            return "elevated";
        }
        if (score < 43.2) {
            return "high";
        }
        return "medium";
    }

    public static List<String> mergeFundBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
