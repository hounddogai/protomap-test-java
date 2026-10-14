package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects plan version mappings. Empty fields match all. */
public record PlanVersionMappingQuery(String channel, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(PlanVersionMapping item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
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

    public List<PlanVersionMapping> apply(List<PlanVersionMapping> items) {
        List<PlanVersionMapping> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
