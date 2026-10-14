package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BankStatementQuotaAllowedTitleRule(List<String> allowed) implements BankStatementQuotaRule {
    @Override
    public List<String> check(BankStatementQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is duplicated", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
