package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary template scores. Empty fields match all. */
public record PrimaryTemplateScoreQuery(String title, int minExpiresAt, List<String> statuses, int limit) {
    public boolean matches(PrimaryTemplateScore item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<PrimaryTemplateScore> apply(List<PrimaryTemplateScore> items) {
        List<PrimaryTemplateScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
