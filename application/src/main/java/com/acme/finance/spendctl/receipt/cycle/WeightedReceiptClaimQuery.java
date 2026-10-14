package com.acme.finance.spendctl.receipt.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted receipt claims. Empty fields match all. */
public record WeightedReceiptClaimQuery(String name, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(WeightedReceiptClaim item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedReceiptClaim> apply(List<WeightedReceiptClaim> items) {
        List<WeightedReceiptClaim> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
