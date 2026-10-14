package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RemeasurementDraftAllowedNameRule(List<String> allowed) implements RemeasurementDraftRule {
    @Override
    public List<String> check(RemeasurementDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is expired", item.getName())));
        }
        return new ArrayList<>();
    }
}
