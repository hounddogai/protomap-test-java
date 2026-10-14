package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy right of use assignments. Empty fields match all. */
public record LegacyRightOfUseAssignmentQuery(String name, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(LegacyRightOfUseAssignment item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyRightOfUseAssignment> apply(List<LegacyRightOfUseAssignment> items) {
        List<LegacyRightOfUseAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
