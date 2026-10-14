package com.acme.finance.cashmgmt.sweep.allocation;

import java.util.ArrayList;
import java.util.List;

public record CappedSweepBundleRequiredInvoiceRefRule(String message) implements CappedSweepBundleRule {
    @Override
    public List<String> check(CappedSweepBundle item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
