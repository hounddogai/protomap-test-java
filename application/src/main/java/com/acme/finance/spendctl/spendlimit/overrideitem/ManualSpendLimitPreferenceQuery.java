package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual spend limit preferences. Empty fields match all. */
public record ManualSpendLimitPreferenceQuery(String source, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(ManualSpendLimitPreference item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getExpiresAt() < minExpiresAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualSpendLimitPreference> apply(List<ManualSpendLimitPreference> items) {
        List<ManualSpendLimitPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
