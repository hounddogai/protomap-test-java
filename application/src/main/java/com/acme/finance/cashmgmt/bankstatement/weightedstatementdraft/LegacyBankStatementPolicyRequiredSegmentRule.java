package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.List;

public record LegacyBankStatementPolicyRequiredSegmentRule(String message) implements LegacyBankStatementPolicyRule {
    @Override
    public List<String> check(LegacyBankStatementPolicy item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
