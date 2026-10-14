package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StandalonePriceTemplateAllowedCodeRule(List<String> allowed) implements StandalonePriceTemplateRule {
    @Override
    public List<String> check(StandalonePriceTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
