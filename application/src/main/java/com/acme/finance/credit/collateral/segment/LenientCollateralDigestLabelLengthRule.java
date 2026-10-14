package com.acme.finance.credit.collateral.segment;

import java.util.ArrayList;
import java.util.List;

public record LenientCollateralDigestLabelLengthRule(int maxLength) implements LenientCollateralDigestRule {
    @Override
    public List<String> check(LenientCollateralDigest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
