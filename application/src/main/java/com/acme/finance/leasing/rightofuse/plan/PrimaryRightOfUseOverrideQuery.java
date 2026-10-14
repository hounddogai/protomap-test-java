package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary right of use overrides. Empty fields match all. */
public record PrimaryRightOfUseOverrideQuery(String channel, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(PrimaryRightOfUseOverride item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryRightOfUseOverride> apply(List<PrimaryRightOfUseOverride> items) {
        List<PrimaryRightOfUseOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
