package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive bank statement quotas. Empty fields match all. */
public record AdaptiveBankStatementQuotaQuery(String unit, int minVersion, List<String> statuses, int limit) {
    public boolean matches(AdaptiveBankStatementQuota item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveBankStatementQuota> apply(List<AdaptiveBankStatementQuota> items) {
        List<AdaptiveBankStatementQuota> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
