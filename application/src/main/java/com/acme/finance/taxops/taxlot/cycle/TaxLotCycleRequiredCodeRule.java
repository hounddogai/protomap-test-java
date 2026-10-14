package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.List;

public record TaxLotCycleRequiredCodeRule(String message) implements TaxLotCycleRule {
    @Override
    public List<String> check(TaxLotCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
