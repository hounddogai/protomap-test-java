package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public record ManualCollateralSegmentInvoiceRefLengthRule(int maxLength) implements ManualCollateralSegmentRule {
    @Override
    public List<String> check(ManualCollateralSegment item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
