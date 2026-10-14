package com.acme.finance.credit.collateral.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CollateralRecordRequiredLabelRule(String message) implements CollateralRecordRule {
    @Override
    public List<String> check(CollateralRecord item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
