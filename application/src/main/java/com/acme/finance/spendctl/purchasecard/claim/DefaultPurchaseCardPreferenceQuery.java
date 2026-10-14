package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default purchase card preferences. Empty fields match all. */
public record DefaultPurchaseCardPreferenceQuery(String label, int minSequence, List<String> statuses, int limit) {
    public boolean matches(DefaultPurchaseCardPreference item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultPurchaseCardPreference> apply(List<DefaultPurchaseCardPreference> items) {
        List<DefaultPurchaseCardPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
