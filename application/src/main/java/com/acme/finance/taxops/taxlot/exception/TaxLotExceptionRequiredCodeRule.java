package com.acme.finance.taxops.taxlot.exception;

import java.util.ArrayList;
import java.util.List;

public record TaxLotExceptionRequiredCodeRule(String message) implements TaxLotExceptionRule {
    @Override
    public List<String> check(TaxLotException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
