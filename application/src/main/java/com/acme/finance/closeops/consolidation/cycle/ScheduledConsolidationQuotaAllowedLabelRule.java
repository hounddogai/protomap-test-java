package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledConsolidationQuotaAllowedLabelRule(
        List<String> allowed) implements ScheduledConsolidationQuotaRule {
    @Override
    public List<String> check(ScheduledConsolidationQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is too long", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
