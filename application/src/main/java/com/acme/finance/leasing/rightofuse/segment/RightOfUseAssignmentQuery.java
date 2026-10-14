package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects right of use assignments. Empty fields match all. */
public record RightOfUseAssignmentQuery(String source, int minLimit, List<String> statuses, int limit) {
    public boolean matches(RightOfUseAssignment item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RightOfUseAssignment> apply(List<RightOfUseAssignment> items) {
        List<RightOfUseAssignment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
