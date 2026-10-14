package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.ArrayList;
import java.util.List;

public record CashPositionSnapshotRequiredInvoiceRefRule(String message) implements CashPositionSnapshotRule {
    @Override
    public List<String> check(CashPositionSnapshot item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
