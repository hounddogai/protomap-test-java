package com.acme.finance.investor.capitalcall.primarycallestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingCapitalCallEstimateAllowedDescriptionRule(
        List<String> allowed) implements RollingCapitalCallEstimateRule {
    @Override
    public List<String> check(RollingCapitalCallEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is above maximum", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
