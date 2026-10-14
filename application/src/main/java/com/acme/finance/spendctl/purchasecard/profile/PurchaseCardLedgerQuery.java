package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects purchase card ledgers. Empty fields match all. */
public record PurchaseCardLedgerQuery(String source, double minScore, List<String> statuses, int limit) {
    public boolean matches(PurchaseCardLedger item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PurchaseCardLedger> apply(List<PurchaseCardLedger> items) {
        List<PurchaseCardLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
