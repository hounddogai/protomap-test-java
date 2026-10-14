package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.ArrayList;
import java.util.List;

public record BatchedCollateralBaselineExternalRefLengthRule(int maxLength) implements BatchedCollateralBaselineRule {
    @Override
    public List<String> check(BatchedCollateralBaseline item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
