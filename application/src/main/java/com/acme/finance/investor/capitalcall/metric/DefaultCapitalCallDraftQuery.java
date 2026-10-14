package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default capital call drafts. Empty fields match all. */
public record DefaultCapitalCallDraftQuery(String name, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(DefaultCapitalCallDraft item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultCapitalCallDraft> apply(List<DefaultCapitalCallDraft> items) {
        List<DefaultCapitalCallDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
