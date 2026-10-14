package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects legacy right of use drafts. Empty fields match all. */
public record LegacyRightOfUseDraftQuery(String title, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(LegacyRightOfUseDraft item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<LegacyRightOfUseDraft> apply(List<LegacyRightOfUseDraft> items) {
        List<LegacyRightOfUseDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
