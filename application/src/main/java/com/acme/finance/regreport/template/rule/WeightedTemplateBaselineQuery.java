package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted template baselines. Empty fields match all. */
public record WeightedTemplateBaselineQuery(String locale, double minFloorValue, List<String> statuses, int limit) {
    public boolean matches(WeightedTemplateBaseline item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getFloorValue() < minFloorValue) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<WeightedTemplateBaseline> apply(List<WeightedTemplateBaseline> items) {
        List<WeightedTemplateBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
