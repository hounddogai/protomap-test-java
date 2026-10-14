package com.acme.finance.taxops.taxlot.preference;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxLotAuditDescriptionLengthRule(int maxLength) implements ScheduledTaxLotAuditRule {
    @Override
    public List<String> check(ScheduledTaxLotAudit item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
