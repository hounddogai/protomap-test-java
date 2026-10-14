package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AmortizationMappingAllowedTitleRule(List<String> allowed) implements AmortizationMappingRule {
    @Override
    public List<String> check(AmortizationMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is stale", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
