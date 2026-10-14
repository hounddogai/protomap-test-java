package com.acme.finance.taxops.provision.exception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered provision profiles. Empty fields match all. */
public record TieredProvisionProfileQuery(String unit, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(TieredProvisionProfile item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<TieredProvisionProfile> apply(List<TieredProvisionProfile> items) {
        List<TieredProvisionProfile> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
