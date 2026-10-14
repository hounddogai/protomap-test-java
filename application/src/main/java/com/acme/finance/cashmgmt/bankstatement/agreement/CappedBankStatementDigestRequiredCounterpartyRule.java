package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.List;

public record CappedBankStatementDigestRequiredCounterpartyRule(
        String message) implements CappedBankStatementDigestRule {
    @Override
    public List<String> check(CappedBankStatementDigest item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
