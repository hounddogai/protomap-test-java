package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.List;

public record CollateralLedgerRequiredNameRule(String message) implements CollateralLedgerRule {
    @Override
    public List<String> check(CollateralLedger item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
