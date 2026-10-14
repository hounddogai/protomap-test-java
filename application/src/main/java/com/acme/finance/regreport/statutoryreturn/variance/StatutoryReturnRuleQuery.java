package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return rules. Empty fields match all. */
public record StatutoryReturnRuleQuery(String category, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnRule item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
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

    public List<StatutoryReturnRule> apply(List<StatutoryReturnRule> items) {
        List<StatutoryReturnRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
