package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient validation adjustments. Empty fields match all. */
public record LenientValidationAdjustmentQuery(String unit, int minVersion, List<String> statuses, int limit) {
    public boolean matches(LenientValidationAdjustment item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientValidationAdjustment> apply(List<LenientValidationAdjustment> items) {
        List<LenientValidationAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
