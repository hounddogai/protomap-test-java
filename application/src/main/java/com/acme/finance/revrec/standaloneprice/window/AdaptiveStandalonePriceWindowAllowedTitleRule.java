package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveStandalonePriceWindowAllowedTitleRule(
        List<String> allowed) implements AdaptiveStandalonePriceWindowRule {
    @Override
    public List<String> check(AdaptiveStandalonePriceWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is not allowed", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
