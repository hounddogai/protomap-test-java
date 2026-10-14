package com.acme.finance.taxops.filing.filingclaim;

import java.util.ArrayList;
import java.util.List;

public record RollingFilingClaimCostCenterLengthRule(int maxLength) implements RollingFilingClaimRule {
    @Override
    public List<String> check(RollingFilingClaim item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
