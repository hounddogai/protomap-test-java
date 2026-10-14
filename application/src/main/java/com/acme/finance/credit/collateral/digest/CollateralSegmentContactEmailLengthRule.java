package com.acme.finance.credit.collateral.digest;

import java.util.ArrayList;
import java.util.List;

public record CollateralSegmentContactEmailLengthRule(int maxLength) implements CollateralSegmentRule {
    @Override
    public List<String> check(CollateralSegment item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
