package com.acme.finance.regreport.statutoryreturn.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects statutory return notices. Empty fields match all. */
public record StatutoryReturnNoticeQuery(String name, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(StatutoryReturnNotice item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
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

    public List<StatutoryReturnNotice> apply(List<StatutoryReturnNotice> items) {
        List<StatutoryReturnNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
