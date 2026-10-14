package com.acme.finance.leasing.remeasurement.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RemeasurementMappingAllowedCodeRule(List<String> allowed) implements RemeasurementMappingRule {
    @Override
    public List<String> check(RemeasurementMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is inconsistent", item.getCode())));
        }
        return new ArrayList<>();
    }
}
