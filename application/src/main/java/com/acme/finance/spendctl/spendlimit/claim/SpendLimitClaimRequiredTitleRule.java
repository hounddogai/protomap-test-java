package com.acme.finance.spendctl.spendlimit.claim;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitClaimRequiredTitleRule(String message) implements SpendLimitClaimRule {
    @Override
    public List<String> check(SpendLimitClaim item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
