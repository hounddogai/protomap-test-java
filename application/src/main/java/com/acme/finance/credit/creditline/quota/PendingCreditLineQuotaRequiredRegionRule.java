package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineQuotaRequiredRegionRule(String message) implements PendingCreditLineQuotaRule {
    @Override
    public List<String> check(PendingCreditLineQuota item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
