package com.acme.finance.credit.collateral.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CollateralRecordRequiredUnitRule(String message) implements CollateralRecordRule {
    @Override
    public List<String> check(CollateralRecord item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
