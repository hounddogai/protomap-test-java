package com.acme.finance.credit.collateral.digest;

import java.util.ArrayList;
import java.util.List;

public record CollateralSegmentCodeLengthRule(int maxLength) implements CollateralSegmentRule {
    @Override
    public List<String> check(CollateralSegment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
