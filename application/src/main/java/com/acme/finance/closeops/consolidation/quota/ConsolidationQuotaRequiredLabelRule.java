package com.acme.finance.closeops.consolidation.quota;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationQuotaRequiredLabelRule(String message) implements ConsolidationQuotaRule {
    @Override
    public List<String> check(ConsolidationQuota item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
