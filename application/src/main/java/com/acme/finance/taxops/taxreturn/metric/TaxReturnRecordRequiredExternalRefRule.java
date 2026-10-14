package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnRecordRequiredExternalRefRule(String message) implements TaxReturnRecordRule {
    @Override
    public List<String> check(TaxReturnRecord item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
