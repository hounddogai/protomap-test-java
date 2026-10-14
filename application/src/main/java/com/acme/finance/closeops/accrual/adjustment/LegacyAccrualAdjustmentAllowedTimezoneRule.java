package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyAccrualAdjustmentAllowedTimezoneRule(List<String> allowed) implements LegacyAccrualAdjustmentRule {
    @Override
    public List<String> check(LegacyAccrualAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is not allowed", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
