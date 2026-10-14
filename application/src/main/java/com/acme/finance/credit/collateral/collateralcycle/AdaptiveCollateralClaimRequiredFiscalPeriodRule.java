package com.acme.finance.credit.collateral.collateralcycle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCollateralClaimRequiredFiscalPeriodRule(String message) implements AdaptiveCollateralClaimRule {
    @Override
    public List<String> check(AdaptiveCollateralClaim item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
