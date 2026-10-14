package com.acme.finance.taxops.taxlot.audit;

import java.util.ArrayList;
import java.util.List;

public record TaxLotDigestNameLengthRule(int maxLength) implements TaxLotDigestRule {
    @Override
    public List<String> check(TaxLotDigest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
