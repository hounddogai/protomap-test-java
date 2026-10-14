package com.acme.finance.fpna.planversion.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionSlotRequiredLabelRule(String message) implements PlanVersionSlotRule {
    @Override
    public List<String> check(PlanVersionSlot item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
