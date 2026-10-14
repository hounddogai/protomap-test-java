package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.ArrayList;
import java.util.List;

public record LegacyBankStatementRuleRequiredChannelRule(String message) implements LegacyBankStatementRuleRule {
    @Override
    public List<String> check(LegacyBankStatementRule item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
