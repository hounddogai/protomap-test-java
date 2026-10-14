package com.acme.finance.credit.collateral.threshold;

import java.util.ArrayList;
import java.util.List;

public record GlobalCollateralLedgerChannelLengthRule(int maxLength) implements GlobalCollateralLedgerRule {
    @Override
    public List<String> check(GlobalCollateralLedger item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
