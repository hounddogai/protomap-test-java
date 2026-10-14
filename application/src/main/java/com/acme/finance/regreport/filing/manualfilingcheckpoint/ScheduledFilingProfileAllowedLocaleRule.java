package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledFilingProfileAllowedLocaleRule(List<String> allowed) implements ScheduledFilingProfileRule {
    @Override
    public List<String> check(ScheduledFilingProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLocale()))) {
            return new ArrayList<>(List.of(String.format("locale %s is duplicated", item.getLocale())));
        }
        return new ArrayList<>();
    }
}
