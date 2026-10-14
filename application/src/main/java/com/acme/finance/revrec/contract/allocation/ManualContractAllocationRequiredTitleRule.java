package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.List;

public record ManualContractAllocationRequiredTitleRule(String message) implements ManualContractAllocationRule {
    @Override
    public List<String> check(ManualContractAllocation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
