package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling right of use milestones. Empty fields match all. */
public record RollingRightOfUseMilestoneQuery(String source, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(RollingRightOfUseMilestone item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingRightOfUseMilestone> apply(List<RollingRightOfUseMilestone> items) {
        List<RollingRightOfUseMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
