package com.acme.finance.cashmgmt.bankstatement.milestone;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveBankStatementRecordNameLengthRule(int maxLength) implements AdaptiveBankStatementRecordRule {
    @Override
    public List<String> check(AdaptiveBankStatementRecord item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
