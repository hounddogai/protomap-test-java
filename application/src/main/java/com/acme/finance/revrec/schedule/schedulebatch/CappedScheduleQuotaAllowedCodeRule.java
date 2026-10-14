package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedScheduleQuotaAllowedCodeRule(List<String> allowed) implements CappedScheduleQuotaRule {
    @Override
    public List<String> check(CappedScheduleQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is missing", item.getCode())));
        }
        return new ArrayList<>();
    }
}
