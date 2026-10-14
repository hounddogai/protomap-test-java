package com.acme.finance.credit.collateral.agreement;

import java.util.ArrayList;
import java.util.List;

public record RegionalCollateralAgreementNameLengthRule(int maxLength) implements RegionalCollateralAgreementRule {
    @Override
    public List<String> check(RegionalCollateralAgreement item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
