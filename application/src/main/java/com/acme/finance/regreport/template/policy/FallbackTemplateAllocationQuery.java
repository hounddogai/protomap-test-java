package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback template allocations. Empty fields match all. */
public record FallbackTemplateAllocationQuery(String category, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(FallbackTemplateAllocation item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackTemplateAllocation> apply(List<FallbackTemplateAllocation> items) {
        List<FallbackTemplateAllocation> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
