package com.acme.finance.credit.collateral.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CollateralBundleRequiredLedgerCodeRule(String message) implements CollateralBundleRule {
    @Override
    public List<String> check(CollateralBundle item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
