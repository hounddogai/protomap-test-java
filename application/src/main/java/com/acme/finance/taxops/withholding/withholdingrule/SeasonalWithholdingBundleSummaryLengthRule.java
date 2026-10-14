package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.List;

public record SeasonalWithholdingBundleSummaryLengthRule(int maxLength) implements SeasonalWithholdingBundleRule {
    @Override
    public List<String> check(SeasonalWithholdingBundle item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
