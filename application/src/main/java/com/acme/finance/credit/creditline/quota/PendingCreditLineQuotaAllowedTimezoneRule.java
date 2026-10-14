package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineQuotaAllowedTimezoneRule(List<String> allowed) implements PendingCreditLineQuotaRule {
    @Override
    public List<String> check(PendingCreditLineQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is not allowed", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
