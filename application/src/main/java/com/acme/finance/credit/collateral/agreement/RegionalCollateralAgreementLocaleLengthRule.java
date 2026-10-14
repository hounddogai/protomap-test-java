package com.acme.finance.credit.collateral.agreement;

import java.util.ArrayList;
import java.util.List;

public record RegionalCollateralAgreementLocaleLengthRule(int maxLength) implements RegionalCollateralAgreementRule {
    @Override
    public List<String> check(RegionalCollateralAgreement item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
