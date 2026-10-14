package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ConsolidationReservationAllowedLabelRule(List<String> allowed) implements ConsolidationReservationRule {
    @Override
    public List<String> check(ConsolidationReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is stale", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
