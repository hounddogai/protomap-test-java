package com.acme.finance.credit.collateral.manifest;

import java.util.ArrayList;
import java.util.List;

public record CappedCollateralManifestRequiredLedgerCodeRule(String message) implements CappedCollateralManifestRule {
    @Override
    public List<String> check(CappedCollateralManifest item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
