package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReconciliationForecastAllowedLabelRule(List<String> allowed) implements ReconciliationForecastRule {
    @Override
    public List<String> check(ReconciliationForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is not allowed", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
