package com.acme.finance.taxops.taxlot.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record TaxLotMappingRequiredSourceRule(String message) implements TaxLotMappingRule {
    @Override
    public List<String> check(TaxLotMapping item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
