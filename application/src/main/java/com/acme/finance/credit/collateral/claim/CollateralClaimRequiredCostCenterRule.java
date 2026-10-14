package com.acme.finance.credit.collateral.claim;

import java.util.ArrayList;
import java.util.List;

public record CollateralClaimRequiredCostCenterRule(String message) implements CollateralClaimRule {
    @Override
    public List<String> check(CollateralClaim item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
