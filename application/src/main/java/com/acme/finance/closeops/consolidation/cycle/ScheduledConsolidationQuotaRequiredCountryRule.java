package com.acme.finance.closeops.consolidation.cycle;

import java.util.ArrayList;
import java.util.List;

public record ScheduledConsolidationQuotaRequiredCountryRule(
        String message) implements ScheduledConsolidationQuotaRule {
    @Override
    public List<String> check(ScheduledConsolidationQuota item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
