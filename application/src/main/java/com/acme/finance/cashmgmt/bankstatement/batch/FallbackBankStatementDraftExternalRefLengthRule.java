package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.List;

public record FallbackBankStatementDraftExternalRefLengthRule(int maxLength) implements FallbackBankStatementDraftRule {
    @Override
    public List<String> check(FallbackBankStatementDraft item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
