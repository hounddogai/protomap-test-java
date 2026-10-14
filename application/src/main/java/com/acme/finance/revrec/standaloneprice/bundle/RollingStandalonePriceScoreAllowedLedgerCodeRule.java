package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingStandalonePriceScoreAllowedLedgerCodeRule(
        List<String> allowed) implements RollingStandalonePriceScoreRule {
    @Override
    public List<String> check(RollingStandalonePriceScore item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLedgerCode()))) {
            return new ArrayList<>(List.of(String.format("ledger code %s is out of range", item.getLedgerCode())));
        }
        return new ArrayList<>();
    }
}
