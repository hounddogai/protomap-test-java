package com.acme.finance.taxops.taxlot.audit;

import java.util.ArrayList;
import java.util.List;

public record TaxLotDigestRequiredCodeRule(String message) implements TaxLotDigestRule {
    @Override
    public List<String> check(TaxLotDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
