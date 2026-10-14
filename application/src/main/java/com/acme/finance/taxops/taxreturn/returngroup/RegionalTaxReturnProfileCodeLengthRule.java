package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record RegionalTaxReturnProfileCodeLengthRule(int maxLength) implements RegionalTaxReturnProfileRule {
    @Override
    public List<String> check(RegionalTaxReturnProfile item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
