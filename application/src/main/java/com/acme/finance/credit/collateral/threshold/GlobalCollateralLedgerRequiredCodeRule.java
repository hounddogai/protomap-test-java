package com.acme.finance.credit.collateral.threshold;

import java.util.ArrayList;
import java.util.List;

public record GlobalCollateralLedgerRequiredCodeRule(String message) implements GlobalCollateralLedgerRule {
    @Override
    public List<String> check(GlobalCollateralLedger item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
