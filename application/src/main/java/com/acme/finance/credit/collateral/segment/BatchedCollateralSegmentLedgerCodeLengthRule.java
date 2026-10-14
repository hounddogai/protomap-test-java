package com.acme.finance.credit.collateral.segment;

import java.util.ArrayList;
import java.util.List;

public record BatchedCollateralSegmentLedgerCodeLengthRule(int maxLength) implements BatchedCollateralSegmentRule {
    @Override
    public List<String> check(BatchedCollateralSegment item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
