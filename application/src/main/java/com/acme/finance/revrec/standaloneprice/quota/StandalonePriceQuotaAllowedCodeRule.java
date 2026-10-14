package com.acme.finance.revrec.standaloneprice.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StandalonePriceQuotaAllowedCodeRule(List<String> allowed) implements StandalonePriceQuotaRule {
    @Override
    public List<String> check(StandalonePriceQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is out of range", item.getCode())));
        }
        return new ArrayList<>();
    }
}
