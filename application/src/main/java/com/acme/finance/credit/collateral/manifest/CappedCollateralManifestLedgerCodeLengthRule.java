package com.acme.finance.credit.collateral.manifest;

import java.util.ArrayList;
import java.util.List;

public record CappedCollateralManifestLedgerCodeLengthRule(int maxLength) implements CappedCollateralManifestRule {
    @Override
    public List<String> check(CappedCollateralManifest item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
