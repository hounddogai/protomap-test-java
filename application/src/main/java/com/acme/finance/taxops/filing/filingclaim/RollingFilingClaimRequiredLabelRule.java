package com.acme.finance.taxops.filing.filingclaim;

import java.util.ArrayList;
import java.util.List;

public record RollingFilingClaimRequiredLabelRule(String message) implements RollingFilingClaimRule {
    @Override
    public List<String> check(RollingFilingClaim item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
