package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary vendor spend rollups. Empty fields match all. */
public record PrimaryVendorSpendRollupQuery(String source, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(PrimaryVendorSpendRollup item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryVendorSpendRollup> apply(List<PrimaryVendorSpendRollup> items) {
        List<PrimaryVendorSpendRollup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
