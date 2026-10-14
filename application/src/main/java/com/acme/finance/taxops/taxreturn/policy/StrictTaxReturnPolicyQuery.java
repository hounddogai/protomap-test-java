package com.acme.finance.taxops.taxreturn.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict tax return policies. Empty fields match all. */
public record StrictTaxReturnPolicyQuery(String region, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(StrictTaxReturnPolicy item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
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

    public List<StrictTaxReturnPolicy> apply(List<StrictTaxReturnPolicy> items) {
        List<StrictTaxReturnPolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
