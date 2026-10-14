package com.acme.finance.investor.capitalcall.budget;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallQuotaCodeLengthRule(int maxLength) implements CapitalCallQuotaRule {
    @Override
    public List<String> check(CapitalCallQuota item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
