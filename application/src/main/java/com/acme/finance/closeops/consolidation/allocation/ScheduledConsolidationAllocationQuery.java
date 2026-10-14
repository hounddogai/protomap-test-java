package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled consolidation allocations. Empty fields match all. */
public record ScheduledConsolidationAllocationQuery(
        String source,
        double minTaxRate,
        List<String> statuses,
        int limit) {
    public boolean matches(ScheduledConsolidationAllocation item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledConsolidationAllocation> apply(List<ScheduledConsolidationAllocation> items) {
        List<ScheduledConsolidationAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
