package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.List;

public record BankStatementTemplateCostCenterLengthRule(int maxLength) implements BankStatementTemplateRule {
    @Override
    public List<String> check(BankStatementTemplate item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
