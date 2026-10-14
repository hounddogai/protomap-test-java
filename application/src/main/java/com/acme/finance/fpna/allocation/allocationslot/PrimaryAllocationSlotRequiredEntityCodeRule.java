package com.acme.finance.fpna.allocation.allocationslot;

import java.util.ArrayList;
import java.util.List;

public record PrimaryAllocationSlotRequiredEntityCodeRule(String message) implements PrimaryAllocationSlotRule {
    @Override
    public List<String> check(PrimaryAllocationSlot item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
