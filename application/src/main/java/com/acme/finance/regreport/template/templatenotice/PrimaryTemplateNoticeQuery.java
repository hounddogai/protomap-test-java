package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary template notices. Empty fields match all. */
public record PrimaryTemplateNoticeQuery(String country, int minDurationMinutes, List<String> statuses, int limit) {
    public boolean matches(PrimaryTemplateNotice item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getDurationMinutes() < minDurationMinutes) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PrimaryTemplateNotice> apply(List<PrimaryTemplateNotice> items) {
        List<PrimaryTemplateNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
