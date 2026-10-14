package com.acme.finance.spendctl.receipt.allocation;

import java.util.ArrayList;
import java.util.List;

public record ReceiptAllocationRequiredCostCenterRule(String message) implements ReceiptAllocationRule {
    @Override
    public List<String> check(ReceiptAllocation item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
