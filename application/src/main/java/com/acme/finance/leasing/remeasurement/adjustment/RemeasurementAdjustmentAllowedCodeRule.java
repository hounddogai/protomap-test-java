package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RemeasurementAdjustmentAllowedCodeRule(List<String> allowed) implements RemeasurementAdjustmentRule {
    @Override
    public List<String> check(RemeasurementAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is out of range", item.getCode())));
        }
        return new ArrayList<>();
    }
}
