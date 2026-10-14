package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary vendor spend milestones. Empty fields match all. */
public record PrimaryVendorSpendMilestoneQuery(String label, double minRatio, List<String> statuses, int limit) {
    public boolean matches(PrimaryVendorSpendMilestone item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryVendorSpendMilestone> apply(List<PrimaryVendorSpendMilestone> items) {
        List<PrimaryVendorSpendMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
