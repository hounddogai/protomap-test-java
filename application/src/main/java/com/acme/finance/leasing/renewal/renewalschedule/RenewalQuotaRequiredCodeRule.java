package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;

public record RenewalQuotaRequiredCodeRule(String message) implements RenewalQuotaRule {
    @Override
    public List<String> check(RenewalQuota item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
