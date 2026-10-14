package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public record NavQuotaCodeLengthRule(int maxLength) implements NavQuotaRule {
    @Override
    public List<String> check(NavQuota item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
