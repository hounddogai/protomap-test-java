package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;

public record BatchedPlanVersionSlotRequiredCodeRule(String message) implements BatchedPlanVersionSlotRule {
    @Override
    public List<String> check(BatchedPlanVersionSlot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
