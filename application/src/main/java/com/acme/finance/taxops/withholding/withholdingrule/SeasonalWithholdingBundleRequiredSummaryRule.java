package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.List;

public record SeasonalWithholdingBundleRequiredSummaryRule(String message) implements SeasonalWithholdingBundleRule {
    @Override
    public List<String> check(SeasonalWithholdingBundle item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
