package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered vendor spend milestones. Empty fields match all. */
public record TieredVendorSpendMilestoneQuery(String source, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(TieredVendorSpendMilestone item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getCreatedAt() < minCreatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredVendorSpendMilestone> apply(List<TieredVendorSpendMilestone> items) {
        List<TieredVendorSpendMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
