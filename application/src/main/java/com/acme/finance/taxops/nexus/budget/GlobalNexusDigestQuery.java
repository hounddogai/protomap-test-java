package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global nexus digests. Empty fields match all. */
public record GlobalNexusDigestQuery(String title, double minWeight, List<String> statuses, int limit) {
    public boolean matches(GlobalNexusDigest item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalNexusDigest> apply(List<GlobalNexusDigest> items) {
        List<GlobalNexusDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
