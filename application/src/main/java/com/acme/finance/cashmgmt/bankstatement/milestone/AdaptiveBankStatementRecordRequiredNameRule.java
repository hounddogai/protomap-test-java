package com.acme.finance.cashmgmt.bankstatement.milestone;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveBankStatementRecordRequiredNameRule(String message) implements AdaptiveBankStatementRecordRule {
    @Override
    public List<String> check(AdaptiveBankStatementRecord item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
