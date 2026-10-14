package com.acme.finance.credit.collateral.baseline;

import java.util.ArrayList;
import java.util.List;

public record CollateralBaselineExternalRefLengthRule(int maxLength) implements CollateralBaselineRule {
    @Override
    public List<String> check(CollateralBaseline item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
