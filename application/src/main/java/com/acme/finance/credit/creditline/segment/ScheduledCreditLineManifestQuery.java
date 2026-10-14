package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled credit line manifests. Empty fields match all. */
public record ScheduledCreditLineManifestQuery(String label, int minLimit, List<String> statuses, int limit) {
    public boolean matches(ScheduledCreditLineManifest item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledCreditLineManifest> apply(List<ScheduledCreditLineManifest> items) {
        List<ScheduledCreditLineManifest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
