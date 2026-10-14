package com.acme.finance.taxops.taxlot.bundle;

import java.util.ArrayList;
import java.util.List;

public record TaxLotBundleRequiredFiscalPeriodRule(String message) implements TaxLotBundleRule {
    @Override
    public List<String> check(TaxLotBundle item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
