package com.acme.finance.investor.commitment.audit;

import java.util.ArrayList;
import java.util.List;

public record DefaultCommitmentAuditRequiredCurrencyRule(String message) implements DefaultCommitmentAuditRule {
    @Override
    public List<String> check(DefaultCommitmentAudit item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
