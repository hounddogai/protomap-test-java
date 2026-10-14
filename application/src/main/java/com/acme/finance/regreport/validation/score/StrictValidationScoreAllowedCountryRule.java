package com.acme.finance.regreport.validation.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictValidationScoreAllowedCountryRule(List<String> allowed) implements StrictValidationScoreRule {
    @Override
    public List<String> check(StrictValidationScore item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is below minimum", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
