package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive template slots. Empty fields match all. */
public record AdaptiveTemplateSlotQuery(String region, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(AdaptiveTemplateSlot item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveTemplateSlot> apply(List<AdaptiveTemplateSlot> items) {
        List<AdaptiveTemplateSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
