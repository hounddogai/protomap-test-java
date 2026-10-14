package com.acme.finance.taxops.taxlot.allocation;

import java.util.ArrayList;
import java.util.List;

public record TaxLotSummaryCodeLengthRule(int maxLength) implements TaxLotSummaryRule {
    @Override
    public List<String> check(TaxLotSummary item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
