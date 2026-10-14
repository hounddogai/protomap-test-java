package com.acme.finance.taxops.withholding.adjustment;

import java.util.ArrayList;
import java.util.List;

public record WeightedWithholdingSlotNameLengthRule(int maxLength) implements WeightedWithholdingSlotRule {
    @Override
    public List<String> check(WeightedWithholdingSlot item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
