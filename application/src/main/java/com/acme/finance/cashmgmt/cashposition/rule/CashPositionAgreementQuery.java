package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects cash position agreements. Empty fields match all. */
public record CashPositionAgreementQuery(String title, double minWeight, List<String> statuses, int limit) {
    public boolean matches(CashPositionAgreement item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CashPositionAgreement> apply(List<CashPositionAgreement> items) {
        List<CashPositionAgreement> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
