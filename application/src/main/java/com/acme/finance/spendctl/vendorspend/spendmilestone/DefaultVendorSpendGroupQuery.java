package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default vendor spend groups. Empty fields match all. */
public record DefaultVendorSpendGroupQuery(String segment, double minRatio, List<String> statuses, int limit) {
    public boolean matches(DefaultVendorSpendGroup item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getRatio() < minRatio) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultVendorSpendGroup> apply(List<DefaultVendorSpendGroup> items) {
        List<DefaultVendorSpendGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
