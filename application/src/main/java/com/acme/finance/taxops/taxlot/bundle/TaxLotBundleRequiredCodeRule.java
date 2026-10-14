package com.acme.finance.taxops.taxlot.bundle;

import java.util.ArrayList;
import java.util.List;

public record TaxLotBundleRequiredCodeRule(String message) implements TaxLotBundleRule {
    @Override
    public List<String> check(TaxLotBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
