package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;

public record DefaultTaxLotMappingRequiredCodeRule(String message) implements DefaultTaxLotMappingRule {
    @Override
    public List<String> check(DefaultTaxLotMapping item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
