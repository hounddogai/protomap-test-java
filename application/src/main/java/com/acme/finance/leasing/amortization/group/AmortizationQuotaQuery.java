package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects amortization quotas. Empty fields match all. */
public record AmortizationQuotaQuery(String category, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(AmortizationQuota item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AmortizationQuota> apply(List<AmortizationQuota> items) {
        List<AmortizationQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
