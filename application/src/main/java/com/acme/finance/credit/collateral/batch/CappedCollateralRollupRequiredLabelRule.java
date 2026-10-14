package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public record CappedCollateralRollupRequiredLabelRule(String message) implements CappedCollateralRollupRule {
    @Override
    public List<String> check(CappedCollateralRollup item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
