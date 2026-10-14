package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public record ManualCollateralSegmentRequiredCodeRule(String message) implements ManualCollateralSegmentRule {
    @Override
    public List<String> check(ManualCollateralSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
