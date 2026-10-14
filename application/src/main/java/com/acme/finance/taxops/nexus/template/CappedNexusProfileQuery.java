package com.acme.finance.taxops.nexus.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped nexus profiles. Empty fields match all. */
public record CappedNexusProfileQuery(String channel, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(CappedNexusProfile item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedNexusProfile> apply(List<CappedNexusProfile> items) {
        List<CappedNexusProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
