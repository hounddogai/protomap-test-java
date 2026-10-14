package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects standalone price audits. Empty fields match all. */
public record StandalonePriceAuditQuery(String channel, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(StandalonePriceAudit item) {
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

    public List<StandalonePriceAudit> apply(List<StandalonePriceAudit> items) {
        List<StandalonePriceAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
