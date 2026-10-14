package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback template records. Empty fields match all. */
public record FallbackTemplateRecordQuery(String category, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(FallbackTemplateRecord item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackTemplateRecord> apply(List<FallbackTemplateRecord> items) {
        List<FallbackTemplateRecord> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
