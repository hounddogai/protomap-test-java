package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped accrual rules. Empty fields match all. */
public record CappedAccrualRuleQuery(String name, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(CappedAccrualRule item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedAccrualRule> apply(List<CappedAccrualRule> items) {
        List<CappedAccrualRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
