package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RemeasurementBatchAllowedCodeRule(List<String> allowed) implements RemeasurementBatchRule {
    @Override
    public List<String> check(RemeasurementBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
