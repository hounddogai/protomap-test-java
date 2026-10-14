package com.acme.finance.credit.exposure.entry;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveExposureEntryRequiredTitleRule(String message) implements AdaptiveExposureEntryRule {
    @Override
    public List<String> check(AdaptiveExposureEntry item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
