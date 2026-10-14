package com.acme.finance.credit.collateral.policy;

import java.util.ArrayList;
import java.util.List;

public record CollateralPolicyCodeLengthRule(int maxLength) implements CollateralPolicyRule {
    @Override
    public List<String> check(CollateralPolicy item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
