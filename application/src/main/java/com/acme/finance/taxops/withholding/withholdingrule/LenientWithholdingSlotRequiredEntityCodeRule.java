package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.List;

public record LenientWithholdingSlotRequiredEntityCodeRule(String message) implements LenientWithholdingSlotRule {
    @Override
    public List<String> check(LenientWithholdingSlot item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
