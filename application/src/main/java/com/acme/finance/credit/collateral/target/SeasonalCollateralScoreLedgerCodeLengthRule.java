package com.acme.finance.credit.collateral.target;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCollateralScoreLedgerCodeLengthRule(int maxLength) implements SeasonalCollateralScoreRule {
    @Override
    public List<String> check(SeasonalCollateralScore item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
