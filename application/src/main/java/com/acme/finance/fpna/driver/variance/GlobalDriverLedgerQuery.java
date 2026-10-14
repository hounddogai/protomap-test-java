package com.acme.finance.fpna.driver.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global driver ledgers. Empty fields match all. */
public record GlobalDriverLedgerQuery(String channel, double minAmount, List<String> statuses, int limit) {
    public boolean matches(GlobalDriverLedger item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalDriverLedger> apply(List<GlobalDriverLedger> items) {
        List<GlobalDriverLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
