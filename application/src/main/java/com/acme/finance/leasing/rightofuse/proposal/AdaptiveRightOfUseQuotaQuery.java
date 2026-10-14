package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive right of use quotas. Empty fields match all. */
public record AdaptiveRightOfUseQuotaQuery(String region, double minRate, List<String> statuses, int limit) {
    public boolean matches(AdaptiveRightOfUseQuota item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveRightOfUseQuota> apply(List<AdaptiveRightOfUseQuota> items) {
        List<AdaptiveRightOfUseQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
