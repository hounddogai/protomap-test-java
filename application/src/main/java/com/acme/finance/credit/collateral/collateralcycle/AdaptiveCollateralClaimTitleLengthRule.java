package com.acme.finance.credit.collateral.collateralcycle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCollateralClaimTitleLengthRule(int maxLength) implements AdaptiveCollateralClaimRule {
    @Override
    public List<String> check(AdaptiveCollateralClaim item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
