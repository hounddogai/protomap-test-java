package com.acme.finance.fpna.driver.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalDriverLedgerAllowedTitleRule(List<String> allowed) implements GlobalDriverLedgerRule {
    @Override
    public List<String> check(GlobalDriverLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is too long", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
