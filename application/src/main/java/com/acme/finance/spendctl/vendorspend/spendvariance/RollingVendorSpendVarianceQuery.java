package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling vendor spend variances. Empty fields match all. */
public record RollingVendorSpendVarianceQuery(
        String category,
        double minApprovalLimit,
        List<String> statuses,
        int limit) {
    public boolean matches(RollingVendorSpendVariance item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<RollingVendorSpendVariance> apply(List<RollingVendorSpendVariance> items) {
        List<RollingVendorSpendVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
