package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal bank statement preferences. Empty fields match all. */
public record SeasonalBankStatementPreferenceQuery(String title, int minLimit, List<String> statuses, int limit) {
    public boolean matches(SeasonalBankStatementPreference item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getLimit() < minLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalBankStatementPreference> apply(List<SeasonalBankStatementPreference> items) {
        List<SeasonalBankStatementPreference> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
