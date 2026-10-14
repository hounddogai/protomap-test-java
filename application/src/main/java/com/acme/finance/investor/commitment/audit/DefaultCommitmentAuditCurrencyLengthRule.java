package com.acme.finance.investor.commitment.audit;

import java.util.ArrayList;
import java.util.List;

public record DefaultCommitmentAuditCurrencyLengthRule(int maxLength) implements DefaultCommitmentAuditRule {
    @Override
    public List<String> check(DefaultCommitmentAudit item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
