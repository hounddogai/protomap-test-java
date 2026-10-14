package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public record ManualCollateralSegmentRequiredInvoiceRefRule(String message) implements ManualCollateralSegmentRule {
    @Override
    public List<String> check(ManualCollateralSegment item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
