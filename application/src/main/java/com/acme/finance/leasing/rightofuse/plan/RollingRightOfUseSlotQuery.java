package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling right of use slots. Empty fields match all. */
public record RollingRightOfUseSlotQuery(String label, double minRatio, List<String> statuses, int limit) {
    public boolean matches(RollingRightOfUseSlot item) {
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

    public List<RollingRightOfUseSlot> apply(List<RollingRightOfUseSlot> items) {
        List<RollingRightOfUseSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
