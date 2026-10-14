package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RemeasurementTargetAllowedDescriptionRule(List<String> allowed) implements RemeasurementTargetRule {
    @Override
    public List<String> check(RemeasurementTarget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is not allowed", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
