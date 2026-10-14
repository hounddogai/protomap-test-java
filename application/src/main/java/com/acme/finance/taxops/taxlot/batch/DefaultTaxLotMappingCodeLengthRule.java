package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;

public record DefaultTaxLotMappingCodeLengthRule(int maxLength) implements DefaultTaxLotMappingRule {
    @Override
    public List<String> check(DefaultTaxLotMapping item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
