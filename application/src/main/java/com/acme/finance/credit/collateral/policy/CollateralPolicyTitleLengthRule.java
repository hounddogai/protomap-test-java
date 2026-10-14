package com.acme.finance.credit.collateral.policy;

import java.util.ArrayList;
import java.util.List;

public record CollateralPolicyTitleLengthRule(int maxLength) implements CollateralPolicyRule {
    @Override
    public List<String> check(CollateralPolicy item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
