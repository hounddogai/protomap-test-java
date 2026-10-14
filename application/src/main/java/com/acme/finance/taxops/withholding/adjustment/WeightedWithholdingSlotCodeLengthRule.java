package com.acme.finance.taxops.withholding.adjustment;

import java.util.ArrayList;
import java.util.List;

public record WeightedWithholdingSlotCodeLengthRule(int maxLength) implements WeightedWithholdingSlotRule {
    @Override
    public List<String> check(WeightedWithholdingSlot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
