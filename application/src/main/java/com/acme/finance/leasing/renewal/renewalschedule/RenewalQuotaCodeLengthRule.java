package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;

public record RenewalQuotaCodeLengthRule(int maxLength) implements RenewalQuotaRule {
    @Override
    public List<String> check(RenewalQuota item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
