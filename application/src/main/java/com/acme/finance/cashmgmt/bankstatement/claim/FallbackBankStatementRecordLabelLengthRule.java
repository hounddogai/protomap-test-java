package com.acme.finance.cashmgmt.bankstatement.claim;

import java.util.ArrayList;
import java.util.List;

public record FallbackBankStatementRecordLabelLengthRule(int maxLength) implements FallbackBankStatementRecordRule {
    @Override
    public List<String> check(FallbackBankStatementRecord item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
