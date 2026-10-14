package com.acme.finance.taxops.withholding.slot;

import java.util.ArrayList;
import java.util.List;

public record WithholdingSlotRequiredUnitRule(String message) implements WithholdingSlotRule {
    @Override
    public List<String> check(WithholdingSlot item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
