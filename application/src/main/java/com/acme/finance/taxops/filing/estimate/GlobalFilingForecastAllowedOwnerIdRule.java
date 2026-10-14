package com.acme.finance.taxops.filing.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalFilingForecastAllowedOwnerIdRule(List<String> allowed) implements GlobalFilingForecastRule {
    @Override
    public List<String> check(GlobalFilingForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is missing", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
