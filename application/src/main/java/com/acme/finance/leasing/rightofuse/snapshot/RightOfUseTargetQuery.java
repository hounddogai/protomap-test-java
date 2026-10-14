package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects right of use targets. Empty fields match all. */
public record RightOfUseTargetQuery(String name, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(RightOfUseTarget item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RightOfUseTarget> apply(List<RightOfUseTarget> items) {
        List<RightOfUseTarget> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
