package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy bank statement rules. Empty fields match all. */
public record LegacyBankStatementRuleQuery(String channel, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(LegacyBankStatementRule item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LegacyBankStatementRule> apply(List<LegacyBankStatementRule> items) {
        List<LegacyBankStatementRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
