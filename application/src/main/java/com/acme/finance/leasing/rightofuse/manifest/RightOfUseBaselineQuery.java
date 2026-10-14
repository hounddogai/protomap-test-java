package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects right of use baselines. Empty fields match all. */
public record RightOfUseBaselineQuery(String name, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(RightOfUseBaseline item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RightOfUseBaseline> apply(List<RightOfUseBaseline> items) {
        List<RightOfUseBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
