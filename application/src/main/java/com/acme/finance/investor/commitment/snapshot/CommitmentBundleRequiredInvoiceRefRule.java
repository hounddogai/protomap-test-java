package com.acme.finance.investor.commitment.snapshot;

import java.util.ArrayList;
import java.util.List;

public record CommitmentBundleRequiredInvoiceRefRule(String message) implements CommitmentBundleRule {
    @Override
    public List<String> check(CommitmentBundle item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
