package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects strict statutory return drafts. Empty fields match all. */
public record StrictStatutoryReturnDraftQuery(String country, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(StrictStatutoryReturnDraft item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<StrictStatutoryReturnDraft> apply(List<StrictStatutoryReturnDraft> items) {
        List<StrictStatutoryReturnDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
