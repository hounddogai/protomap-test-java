package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive statutory return drafts. Empty fields match all. */
public record AdaptiveStatutoryReturnDraftQuery(String label, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(AdaptiveStatutoryReturnDraft item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveStatutoryReturnDraft> apply(List<AdaptiveStatutoryReturnDraft> items) {
        List<AdaptiveStatutoryReturnDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
