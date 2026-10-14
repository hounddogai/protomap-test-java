package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalWithholdingBundleAllowedSummaryRule(
        List<String> allowed) implements SeasonalWithholdingBundleRule {
    @Override
    public List<String> check(SeasonalWithholdingBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is inconsistent", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
