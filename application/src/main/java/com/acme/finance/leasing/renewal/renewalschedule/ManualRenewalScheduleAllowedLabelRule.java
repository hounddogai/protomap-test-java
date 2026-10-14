package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualRenewalScheduleAllowedLabelRule(List<String> allowed) implements ManualRenewalScheduleRule {
    @Override
    public List<String> check(ManualRenewalSchedule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is duplicated", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
