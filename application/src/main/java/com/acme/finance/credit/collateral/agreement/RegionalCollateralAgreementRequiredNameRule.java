package com.acme.finance.credit.collateral.agreement;

import java.util.ArrayList;
import java.util.List;

public record RegionalCollateralAgreementRequiredNameRule(String message) implements RegionalCollateralAgreementRule {
    @Override
    public List<String> check(RegionalCollateralAgreement item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
