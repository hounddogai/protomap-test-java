package com.acme.finance.taxops.withholding.claim;

import java.util.ArrayList;
import java.util.List;

public record WithholdingClaimRequiredTitleRule(String message) implements WithholdingClaimRule {
    @Override
    public List<String> check(WithholdingClaim item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
