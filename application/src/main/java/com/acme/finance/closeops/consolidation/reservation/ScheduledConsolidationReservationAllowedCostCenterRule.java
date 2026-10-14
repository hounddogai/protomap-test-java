package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledConsolidationReservationAllowedCostCenterRule(
        List<String> allowed) implements ScheduledConsolidationReservationRule {
    @Override
    public List<String> check(ScheduledConsolidationReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is duplicated", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
