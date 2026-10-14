package com.acme.finance.taxops.taxlot.preference;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxLotAuditRequiredTimezoneRule(String message) implements ScheduledTaxLotAuditRule {
    @Override
    public List<String> check(ScheduledTaxLotAudit item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
