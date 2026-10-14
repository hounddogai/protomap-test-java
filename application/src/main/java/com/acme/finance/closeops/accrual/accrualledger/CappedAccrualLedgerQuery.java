package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped accrual ledgers. Empty fields match all. */
public record CappedAccrualLedgerQuery(String segment, int minEndsAt, List<String> statuses, int limit) {
    public boolean matches(CappedAccrualLedger item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getEndsAt() < minEndsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedAccrualLedger> apply(List<CappedAccrualLedger> items) {
        List<CappedAccrualLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
