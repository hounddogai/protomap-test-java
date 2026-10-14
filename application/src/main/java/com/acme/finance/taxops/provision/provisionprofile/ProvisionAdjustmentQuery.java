package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects provision adjustments. Empty fields match all. */
public record ProvisionAdjustmentQuery(String name, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(ProvisionAdjustment item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getBookingDate() < minBookingDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ProvisionAdjustment> apply(List<ProvisionAdjustment> items) {
        List<ProvisionAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
