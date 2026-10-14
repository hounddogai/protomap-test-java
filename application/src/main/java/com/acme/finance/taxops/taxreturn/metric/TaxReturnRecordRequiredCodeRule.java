package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnRecordRequiredCodeRule(String message) implements TaxReturnRecordRule {
    @Override
    public List<String> check(TaxReturnRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
