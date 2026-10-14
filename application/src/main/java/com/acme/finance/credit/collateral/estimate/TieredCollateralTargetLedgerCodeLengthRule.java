package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.List;

public record TieredCollateralTargetLedgerCodeLengthRule(int maxLength) implements TieredCollateralTargetRule {
    @Override
    public List<String> check(TieredCollateralTarget item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
