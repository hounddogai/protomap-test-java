package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending sweep notices. Empty fields match all. */
public record PendingSweepNoticeQuery(String name, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(PendingSweepNotice item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingSweepNotice> apply(List<PendingSweepNotice> items) {
        List<PendingSweepNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
