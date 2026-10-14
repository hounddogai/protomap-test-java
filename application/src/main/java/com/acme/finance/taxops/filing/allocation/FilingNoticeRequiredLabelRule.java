package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public record FilingNoticeRequiredLabelRule(String message) implements FilingNoticeRule {
    @Override
    public List<String> check(FilingNotice item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
