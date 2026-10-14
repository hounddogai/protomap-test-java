package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal liquidity audits. Empty fields match all. */
public record SeasonalLiquidityAuditQuery(String name, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(SeasonalLiquidityAudit item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<SeasonalLiquidityAudit> apply(List<SeasonalLiquidityAudit> items) {
        List<SeasonalLiquidityAudit> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
