package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;

public record BatchedPlanVersionSlotNameLengthRule(int maxLength) implements BatchedPlanVersionSlotRule {
    @Override
    public List<String> check(BatchedPlanVersionSlot item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
