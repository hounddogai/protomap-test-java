package com.acme.finance.investor.fund.claim;

import java.util.ArrayList;
import java.util.List;

public record FundClaimRequiredTitleRule(String message) implements FundClaimRule {
    @Override
    public List<String> check(FundClaim item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
