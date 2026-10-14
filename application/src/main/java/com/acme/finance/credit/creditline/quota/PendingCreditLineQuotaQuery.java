package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending credit line quotas. Empty fields match all. */
public record PendingCreditLineQuotaQuery(String region, int minRevision, List<String> statuses, int limit) {
    public boolean matches(PendingCreditLineQuota item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingCreditLineQuota> apply(List<PendingCreditLineQuota> items) {
        List<PendingCreditLineQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
