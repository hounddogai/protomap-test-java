package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SubmissionScheduleAllowedLabelRule(List<String> allowed) implements SubmissionScheduleRule {
    @Override
    public List<String> check(SubmissionSchedule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is blocked", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
