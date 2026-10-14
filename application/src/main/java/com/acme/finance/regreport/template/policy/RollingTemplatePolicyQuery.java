package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling template policies. Empty fields match all. */
public record RollingTemplatePolicyQuery(String channel, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(RollingTemplatePolicy item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingTemplatePolicy> apply(List<RollingTemplatePolicy> items) {
        List<RollingTemplatePolicy> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
