package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual covenant records. Empty fields match all. */
public record ManualCovenantRecordQuery(String title, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(ManualCovenantRecord item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualCovenantRecord> apply(List<ManualCovenantRecord> items) {
        List<ManualCovenantRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
