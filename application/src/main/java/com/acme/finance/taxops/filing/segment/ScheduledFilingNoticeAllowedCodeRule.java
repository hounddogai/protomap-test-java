package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledFilingNoticeAllowedCodeRule(List<String> allowed) implements ScheduledFilingNoticeRule {
    @Override
    public List<String> check(ScheduledFilingNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is duplicated", item.getCode())));
        }
        return new ArrayList<>();
    }
}
