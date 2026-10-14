package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects template digests. Empty fields match all. */
public record TemplateDigestQuery(String name, int minBookingDate, List<String> statuses, int limit) {
    public boolean matches(TemplateDigest item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getBookingDate() < minBookingDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TemplateDigest> apply(List<TemplateDigest> items) {
        List<TemplateDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
