package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.List;

public record CollateralSlotRequiredCategoryRule(String message) implements CollateralSlotRule {
    @Override
    public List<String> check(CollateralSlot item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
