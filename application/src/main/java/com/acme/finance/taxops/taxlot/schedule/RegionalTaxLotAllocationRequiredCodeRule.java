package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;

public record RegionalTaxLotAllocationRequiredCodeRule(String message) implements RegionalTaxLotAllocationRule {
    @Override
    public List<String> check(RegionalTaxLotAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
