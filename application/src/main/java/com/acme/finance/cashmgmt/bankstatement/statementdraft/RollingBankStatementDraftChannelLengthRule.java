package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import java.util.ArrayList;
import java.util.List;

public record RollingBankStatementDraftChannelLengthRule(int maxLength) implements RollingBankStatementDraftRule {
    @Override
    public List<String> check(RollingBankStatementDraft item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
