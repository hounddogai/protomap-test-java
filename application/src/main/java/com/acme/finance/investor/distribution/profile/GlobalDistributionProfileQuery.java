package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global distribution profiles. Empty fields match all. */
public record GlobalDistributionProfileQuery(String title, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(GlobalDistributionProfile item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<GlobalDistributionProfile> apply(List<GlobalDistributionProfile> items) {
        List<GlobalDistributionProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
