package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global validation requests. Empty fields match all. */
public record GlobalValidationRequestQuery(String title, int minSequence, List<String> statuses, int limit) {
    public boolean matches(GlobalValidationRequest item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getSequence() < minSequence) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalValidationRequest> apply(List<GlobalValidationRequest> items) {
        List<GlobalValidationRequest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
