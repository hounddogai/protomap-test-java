package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BankStatementTemplateAllowedCostCenterRule(List<String> allowed) implements BankStatementTemplateRule {
    @Override
    public List<String> check(BankStatementTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is stale", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
