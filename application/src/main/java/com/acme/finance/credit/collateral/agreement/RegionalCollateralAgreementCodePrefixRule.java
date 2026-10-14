package com.acme.finance.credit.collateral.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalCollateralAgreementCodePrefixRule(String prefix) implements RegionalCollateralAgreementRule {
    @Override
    public List<String> check(RegionalCollateralAgreement item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
