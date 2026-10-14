package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.List;

public record LenientWithholdingSlotLabelLengthRule(int maxLength) implements LenientWithholdingSlotRule {
    @Override
    public List<String> check(LenientWithholdingSlot item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
