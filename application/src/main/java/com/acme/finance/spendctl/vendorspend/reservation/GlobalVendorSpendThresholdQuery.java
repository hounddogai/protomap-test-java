package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global vendor spend thresholds. Empty fields match all. */
public record GlobalVendorSpendThresholdQuery(
        String segment,
        double minApprovalLimit,
        List<String> statuses,
        int limit) {
    public boolean matches(GlobalVendorSpendThreshold item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalVendorSpendThreshold> apply(List<GlobalVendorSpendThreshold> items) {
        List<GlobalVendorSpendThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
