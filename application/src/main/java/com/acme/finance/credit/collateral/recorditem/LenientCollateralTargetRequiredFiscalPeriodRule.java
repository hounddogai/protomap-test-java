package com.acme.finance.credit.collateral.recorditem;

import java.util.ArrayList;
import java.util.List;

public record LenientCollateralTargetRequiredFiscalPeriodRule(String message) implements LenientCollateralTargetRule {
    @Override
    public List<String> check(LenientCollateralTarget item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
