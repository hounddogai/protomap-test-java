package com.acme.finance.fpna.planversion.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionSlotRequiredCodeRule(String message) implements PlanVersionSlotRule {
    @Override
    public List<String> check(PlanVersionSlot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
