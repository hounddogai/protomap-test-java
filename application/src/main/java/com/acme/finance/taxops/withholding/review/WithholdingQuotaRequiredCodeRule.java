package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;
import java.util.List;

public record WithholdingQuotaRequiredCodeRule(String message) implements WithholdingQuotaRule {
    @Override
    public List<String> check(WithholdingQuota item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
