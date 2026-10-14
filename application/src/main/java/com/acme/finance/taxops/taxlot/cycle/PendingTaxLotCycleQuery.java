package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending tax lot cycles. Empty fields match all. */
public record PendingTaxLotCycleQuery(String name, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(PendingTaxLotCycle item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingTaxLotCycle> apply(List<PendingTaxLotCycle> items) {
        List<PendingTaxLotCycle> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
