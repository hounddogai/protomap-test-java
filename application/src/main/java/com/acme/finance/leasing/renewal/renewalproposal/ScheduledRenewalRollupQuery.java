package com.acme.finance.leasing.renewal.renewalproposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects scheduled renewal rollups. Empty fields match all. */
public record ScheduledRenewalRollupQuery(String source, int minVersion, List<String> statuses, int limit) {
    public boolean matches(ScheduledRenewalRollup item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ScheduledRenewalRollup> apply(List<ScheduledRenewalRollup> items) {
        List<ScheduledRenewalRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
