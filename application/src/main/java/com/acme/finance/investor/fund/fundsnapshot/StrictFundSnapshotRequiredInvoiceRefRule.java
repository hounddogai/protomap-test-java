package com.acme.finance.investor.fund.fundsnapshot;

import java.util.ArrayList;
import java.util.List;

public record StrictFundSnapshotRequiredInvoiceRefRule(String message) implements StrictFundSnapshotRule {
    @Override
    public List<String> check(StrictFundSnapshot item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
