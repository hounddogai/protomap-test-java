package com.acme.finance.taxops.provision.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending provision cycles. Empty fields match all. */
public record PendingProvisionCycleQuery(String region, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(PendingProvisionCycle item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingProvisionCycle> apply(List<PendingProvisionCycle> items) {
        List<PendingProvisionCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
