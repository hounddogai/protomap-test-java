package com.acme.finance.investor.commitment.baseline;

import java.util.ArrayList;
import java.util.List;

public record CommitmentAuditCodeLengthRule(int maxLength) implements CommitmentAuditRule {
    @Override
    public List<String> check(CommitmentAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
