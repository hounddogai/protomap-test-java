package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineSlotAllowedTitleRule(List<String> allowed) implements PendingCreditLineSlotRule {
    @Override
    public List<String> check(PendingCreditLineSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is stale", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
