package com.acme.finance.fpna.scenario.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScenarioAllocationRequiredInvoiceRefRule(String message) implements ScenarioAllocationRule {
    @Override
    public List<String> check(ScenarioAllocation item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
