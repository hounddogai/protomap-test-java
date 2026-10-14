package com.acme.finance.fpna.driver.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredDriverForecastAllowedCodeRule(List<String> allowed) implements TieredDriverForecastRule {
    @Override
    public List<String> check(TieredDriverForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
