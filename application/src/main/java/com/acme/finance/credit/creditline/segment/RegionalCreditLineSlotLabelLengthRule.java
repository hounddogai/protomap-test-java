package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.List;

public record RegionalCreditLineSlotLabelLengthRule(int maxLength) implements RegionalCreditLineSlotRule {
    @Override
    public List<String> check(RegionalCreditLineSlot item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
