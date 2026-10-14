package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;

public record RegionalTaxLotAllocationRequiredNameRule(String message) implements RegionalTaxLotAllocationRule {
    @Override
    public List<String> check(RegionalTaxLotAllocation item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
