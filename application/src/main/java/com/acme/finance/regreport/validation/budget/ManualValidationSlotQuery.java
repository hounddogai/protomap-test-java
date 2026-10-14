package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual validation slots. Empty fields match all. */
public record ManualValidationSlotQuery(String source, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(ManualValidationSlot item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ManualValidationSlot> apply(List<ManualValidationSlot> items) {
        List<ManualValidationSlot> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
