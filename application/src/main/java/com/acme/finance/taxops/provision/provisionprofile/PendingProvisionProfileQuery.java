package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending provision profiles. Empty fields match all. */
public record PendingProvisionProfileQuery(String title, double minScore, List<String> statuses, int limit) {
    public boolean matches(PendingProvisionProfile item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingProvisionProfile> apply(List<PendingProvisionProfile> items) {
        List<PendingProvisionProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
