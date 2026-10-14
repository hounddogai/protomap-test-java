package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedRemeasurementSummaryAllowedCodeRule(
        List<String> allowed) implements CappedRemeasurementSummaryRule {
    @Override
    public List<String> check(CappedRemeasurementSummary item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
