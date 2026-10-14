package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CollateralLedgerCodePrefixRule(String prefix) implements CollateralLedgerRule {
    @Override
    public List<String> check(CollateralLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
