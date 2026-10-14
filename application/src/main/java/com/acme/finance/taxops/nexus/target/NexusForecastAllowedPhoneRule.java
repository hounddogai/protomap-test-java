package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record NexusForecastAllowedPhoneRule(List<String> allowed) implements NexusForecastRule {
    @Override
    public List<String> check(NexusForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is too long", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
