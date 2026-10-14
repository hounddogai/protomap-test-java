package com.acme.finance.taxops.provision.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient provision windows. Empty fields match all. */
public record LenientProvisionWindowQuery(String unit, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(LenientProvisionWindow item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientProvisionWindow> apply(List<LenientProvisionWindow> items) {
        List<LenientProvisionWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
