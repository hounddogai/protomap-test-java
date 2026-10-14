package com.acme.finance.closeops.consolidation.quota;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationQuotaRequiredCodeRule(String message) implements ConsolidationQuotaRule {
    @Override
    public List<String> check(ConsolidationQuota item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
