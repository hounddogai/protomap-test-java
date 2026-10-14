package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient bank statement templates. Empty fields match all. */
public record LenientBankStatementTemplateQuery(String category, int minRevision, List<String> statuses, int limit) {
    public boolean matches(LenientBankStatementTemplate item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getRevision() < minRevision) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientBankStatementTemplate> apply(List<LenientBankStatementTemplate> items) {
        List<LenientBankStatementTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
