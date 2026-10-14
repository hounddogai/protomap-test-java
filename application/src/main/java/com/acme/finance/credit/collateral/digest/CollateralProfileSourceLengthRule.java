package com.acme.finance.credit.collateral.digest;

import java.util.ArrayList;
import java.util.List;

public record CollateralProfileSourceLengthRule(int maxLength) implements CollateralProfileRule {
    @Override
    public List<String> check(CollateralProfile item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
