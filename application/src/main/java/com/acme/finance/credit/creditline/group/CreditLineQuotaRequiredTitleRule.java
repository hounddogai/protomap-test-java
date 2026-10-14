package com.acme.finance.credit.creditline.group;

import java.util.ArrayList;
import java.util.List;

public record CreditLineQuotaRequiredTitleRule(String message) implements CreditLineQuotaRule {
    @Override
    public List<String> check(CreditLineQuota item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
