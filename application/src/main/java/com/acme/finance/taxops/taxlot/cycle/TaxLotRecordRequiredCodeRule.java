package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.List;

public record TaxLotRecordRequiredCodeRule(String message) implements TaxLotRecordRule {
    @Override
    public List<String> check(TaxLotRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
