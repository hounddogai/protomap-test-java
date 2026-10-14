package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictLimitBreachEstimateAllowedExternalRefRule(
        List<String> allowed) implements StrictLimitBreachEstimateRule {
    @Override
    public List<String> check(StrictLimitBreachEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is unknown", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
