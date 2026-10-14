package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.List;

public record CollateralSlotLabelLengthRule(int maxLength) implements CollateralSlotRule {
    @Override
    public List<String> check(CollateralSlot item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
