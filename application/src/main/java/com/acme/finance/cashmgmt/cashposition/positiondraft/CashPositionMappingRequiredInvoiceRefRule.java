package com.acme.finance.cashmgmt.cashposition.positiondraft;

import java.util.ArrayList;
import java.util.List;

public record CashPositionMappingRequiredInvoiceRefRule(String message) implements CashPositionMappingRule {
    @Override
    public List<String> check(CashPositionMapping item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
