package com.acme.finance.regreport.filing.score;

import java.util.ArrayList;
import java.util.List;

public record FilingNoticeRequiredRegionRule(String message) implements FilingNoticeRule {
    @Override
    public List<String> check(FilingNotice item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
