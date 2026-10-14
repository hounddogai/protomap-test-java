package com.acme.finance.fpna.variance.manifest;

import java.util.ArrayList;
import java.util.List;

public record VarianceSlotRequiredDescriptionRule(String message) implements VarianceSlotRule {
    @Override
    public List<String> check(VarianceSlot item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
