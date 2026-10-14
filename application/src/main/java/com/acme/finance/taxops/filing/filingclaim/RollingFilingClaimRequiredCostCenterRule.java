package com.acme.finance.taxops.filing.filingclaim;

import java.util.ArrayList;
import java.util.List;

public record RollingFilingClaimRequiredCostCenterRule(String message) implements RollingFilingClaimRule {
    @Override
    public List<String> check(RollingFilingClaim item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
