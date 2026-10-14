package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback bank statement overrides. Empty fields match all. */
public record FallbackBankStatementOverrideQuery(String source, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(FallbackBankStatementOverride item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackBankStatementOverride> apply(List<FallbackBankStatementOverride> items) {
        List<FallbackBankStatementOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
