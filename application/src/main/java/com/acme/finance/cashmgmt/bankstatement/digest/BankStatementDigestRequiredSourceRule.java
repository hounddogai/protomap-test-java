package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.ArrayList;
import java.util.List;

public record BankStatementDigestRequiredSourceRule(String message) implements BankStatementDigestRule {
    @Override
    public List<String> check(BankStatementDigest item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
