package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual right of use assignments. Empty fields match all. */
public record ManualRightOfUseAssignmentQuery(String title, int minPriority, List<String> statuses, int limit) {
    public boolean matches(ManualRightOfUseAssignment item) {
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

    public List<ManualRightOfUseAssignment> apply(List<ManualRightOfUseAssignment> items) {
        List<ManualRightOfUseAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
