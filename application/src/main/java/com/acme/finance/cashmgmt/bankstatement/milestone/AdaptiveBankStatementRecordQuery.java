package com.acme.finance.cashmgmt.bankstatement.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive bank statement records. Empty fields match all. */
public record AdaptiveBankStatementRecordQuery(String name, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(AdaptiveBankStatementRecord item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<AdaptiveBankStatementRecord> apply(List<AdaptiveBankStatementRecord> items) {
        List<AdaptiveBankStatementRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
