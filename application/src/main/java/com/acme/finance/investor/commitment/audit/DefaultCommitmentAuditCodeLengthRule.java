package com.acme.finance.investor.commitment.audit;

import java.util.ArrayList;
import java.util.List;

public record DefaultCommitmentAuditCodeLengthRule(int maxLength) implements DefaultCommitmentAuditRule {
    @Override
    public List<String> check(DefaultCommitmentAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
