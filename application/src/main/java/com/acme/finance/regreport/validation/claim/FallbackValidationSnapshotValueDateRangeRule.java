package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.List;

public record FallbackValidationSnapshotValueDateRangeRule(int min, int max) implements FallbackValidationSnapshotRule {
    @Override
    public List<String> check(FallbackValidationSnapshot item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
