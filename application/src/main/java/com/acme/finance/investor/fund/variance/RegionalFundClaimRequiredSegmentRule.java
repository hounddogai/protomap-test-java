package com.acme.finance.investor.fund.variance;

import java.util.ArrayList;
import java.util.List;

public record RegionalFundClaimRequiredSegmentRule(String message) implements RegionalFundClaimRule {
    @Override
    public List<String> check(RegionalFundClaim item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
