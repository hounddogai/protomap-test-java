package com.acme.finance.credit.collateral.threshold;

import java.util.ArrayList;
import java.util.List;

public record GlobalCollateralLedgerRequiredChannelRule(String message) implements GlobalCollateralLedgerRule {
    @Override
    public List<String> check(GlobalCollateralLedger item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
