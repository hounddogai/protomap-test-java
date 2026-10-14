package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual right of use rollups. Empty fields match all. */
public record ManualRightOfUseRollupQuery(String name, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(ManualRightOfUseRollup item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<ManualRightOfUseRollup> apply(List<ManualRightOfUseRollup> items) {
        List<ManualRightOfUseRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
