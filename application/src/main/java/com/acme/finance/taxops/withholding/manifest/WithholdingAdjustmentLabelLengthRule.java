package com.acme.finance.taxops.withholding.manifest;

import java.util.ArrayList;
import java.util.List;

public record WithholdingAdjustmentLabelLengthRule(int maxLength) implements WithholdingAdjustmentRule {
    @Override
    public List<String> check(WithholdingAdjustment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
