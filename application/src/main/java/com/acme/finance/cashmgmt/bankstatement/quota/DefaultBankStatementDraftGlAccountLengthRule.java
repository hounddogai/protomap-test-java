package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.ArrayList;
import java.util.List;

public record DefaultBankStatementDraftGlAccountLengthRule(int maxLength) implements DefaultBankStatementDraftRule {
    @Override
    public List<String> check(DefaultBankStatementDraft item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
