package com.acme.finance.credit.collateral.bundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedCollateralBundleLedgerCodeLengthRule(int maxLength) implements BatchedCollateralBundleRule {
    @Override
    public List<String> check(BatchedCollateralBundle item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
