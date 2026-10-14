package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects withholding templates. Empty fields match all. */
public record WithholdingTemplateQuery(String segment, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(WithholdingTemplate item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WithholdingTemplate> apply(List<WithholdingTemplate> items) {
        List<WithholdingTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
