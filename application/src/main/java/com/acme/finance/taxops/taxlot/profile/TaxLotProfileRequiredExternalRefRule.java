package com.acme.finance.taxops.taxlot.profile;

import java.util.ArrayList;
import java.util.List;

public record TaxLotProfileRequiredExternalRefRule(String message) implements TaxLotProfileRule {
    @Override
    public List<String> check(TaxLotProfile item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
