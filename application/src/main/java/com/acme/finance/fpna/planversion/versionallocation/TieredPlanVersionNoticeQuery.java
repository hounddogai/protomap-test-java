package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered plan version notices. Empty fields match all. */
public record TieredPlanVersionNoticeQuery(String unit, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(TieredPlanVersionNotice item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<TieredPlanVersionNotice> apply(List<TieredPlanVersionNotice> items) {
        List<TieredPlanVersionNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
