package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingAllocationForecastAllowedLabelRule(List<String> allowed) implements PendingAllocationForecastRule {
    @Override
    public List<String> check(PendingAllocationForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is above maximum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
