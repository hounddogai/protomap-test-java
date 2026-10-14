package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict billing slots. Empty fields match all. */
public record StrictBillingSlotQuery(String title, int minPriority, List<String> statuses, int limit) {
    public boolean matches(StrictBillingSlot item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictBillingSlot> apply(List<StrictBillingSlot> items) {
        List<StrictBillingSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
