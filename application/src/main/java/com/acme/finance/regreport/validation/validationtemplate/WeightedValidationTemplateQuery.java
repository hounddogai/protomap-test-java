package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects weighted validation templates. Empty fields match all. */
public record WeightedValidationTemplateQuery(String channel, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(WeightedValidationTemplate item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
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

    public List<WeightedValidationTemplate> apply(List<WeightedValidationTemplate> items) {
        List<WeightedValidationTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
