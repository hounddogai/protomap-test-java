package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary policy breach ledgers. Empty fields match all. */
public record PrimaryPolicyBreachLedgerQuery(String source, int minRetries, List<String> statuses, int limit) {
    public boolean matches(PrimaryPolicyBreachLedger item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryPolicyBreachLedger> apply(List<PrimaryPolicyBreachLedger> items) {
        List<PrimaryPolicyBreachLedger> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
