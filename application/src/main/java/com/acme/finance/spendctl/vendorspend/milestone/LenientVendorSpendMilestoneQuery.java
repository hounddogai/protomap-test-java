package com.acme.finance.spendctl.vendorspend.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient vendor spend milestones. Empty fields match all. */
public record LenientVendorSpendMilestoneQuery(String unit, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(LenientVendorSpendMilestone item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientVendorSpendMilestone> apply(List<LenientVendorSpendMilestone> items) {
        List<LenientVendorSpendMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
