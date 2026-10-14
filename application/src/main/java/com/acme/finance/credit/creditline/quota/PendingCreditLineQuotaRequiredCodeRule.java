package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineQuotaRequiredCodeRule(String message) implements PendingCreditLineQuotaRule {
    @Override
    public List<String> check(PendingCreditLineQuota item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
