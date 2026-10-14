package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledDistributionForecastAllowedNotesRule(
        List<String> allowed) implements ScheduledDistributionForecastRule {
    @Override
    public List<String> check(ScheduledDistributionForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is below minimum", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
