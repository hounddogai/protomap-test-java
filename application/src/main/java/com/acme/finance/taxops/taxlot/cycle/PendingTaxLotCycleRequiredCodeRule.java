package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.List;

public record PendingTaxLotCycleRequiredCodeRule(String message) implements PendingTaxLotCycleRule {
    @Override
    public List<String> check(PendingTaxLotCycle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
