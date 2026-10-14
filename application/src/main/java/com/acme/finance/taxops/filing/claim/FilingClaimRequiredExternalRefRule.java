package com.acme.finance.taxops.filing.claim;

import java.util.ArrayList;
import java.util.List;

public record FilingClaimRequiredExternalRefRule(String message) implements FilingClaimRule {
    @Override
    public List<String> check(FilingClaim item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
