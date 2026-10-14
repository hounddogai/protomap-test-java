package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public record ManualCollateralSegmentTitleLengthRule(int maxLength) implements ManualCollateralSegmentRule {
    @Override
    public List<String> check(ManualCollateralSegment item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
