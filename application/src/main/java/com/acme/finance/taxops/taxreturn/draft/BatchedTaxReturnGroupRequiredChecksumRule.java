package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.List;

public record BatchedTaxReturnGroupRequiredChecksumRule(String message) implements BatchedTaxReturnGroupRule {
    @Override
    public List<String> check(BatchedTaxReturnGroup item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
