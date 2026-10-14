package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects collateral ledgers. Empty fields match all. */
public record CollateralLedgerQuery(String name, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(CollateralLedger item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CollateralLedger> apply(List<CollateralLedger> items) {
        List<CollateralLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
