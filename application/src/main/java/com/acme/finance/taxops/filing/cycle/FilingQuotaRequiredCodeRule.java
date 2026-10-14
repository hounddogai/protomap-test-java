package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;
import java.util.List;

public record FilingQuotaRequiredCodeRule(String message) implements FilingQuotaRule {
    @Override
    public List<String> check(FilingQuota item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
