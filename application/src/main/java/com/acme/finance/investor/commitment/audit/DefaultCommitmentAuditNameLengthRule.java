package com.acme.finance.investor.commitment.audit;

import java.util.ArrayList;
import java.util.List;

public record DefaultCommitmentAuditNameLengthRule(int maxLength) implements DefaultCommitmentAuditRule {
    @Override
    public List<String> check(DefaultCommitmentAudit item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
