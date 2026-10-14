package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RemeasurementOverrideAllowedCodeRule(List<String> allowed) implements RemeasurementOverrideRule {
    @Override
    public List<String> check(RemeasurementOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is missing", item.getCode())));
        }
        return new ArrayList<>();
    }
}
