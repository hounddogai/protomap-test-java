package com.acme.finance.taxops.nexus.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects batched nexus profiles. Empty fields match all. */
public record BatchedNexusProfileQuery(String title, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(BatchedNexusProfile item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<BatchedNexusProfile> apply(List<BatchedNexusProfile> items) {
        List<BatchedNexusProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
