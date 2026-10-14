package com.acme.finance.credit.collateral.claim;

import java.util.ArrayList;
import java.util.List;

public record CollateralClaimLabelLengthRule(int maxLength) implements CollateralClaimRule {
    @Override
    public List<String> check(CollateralClaim item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
