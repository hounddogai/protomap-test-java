package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary receipt rules. Empty fields match all. */
public record PrimaryReceiptRuleQuery(String name, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(PrimaryReceiptRule item) {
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

    public List<PrimaryReceiptRule> apply(List<PrimaryReceiptRule> items) {
        List<PrimaryReceiptRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
