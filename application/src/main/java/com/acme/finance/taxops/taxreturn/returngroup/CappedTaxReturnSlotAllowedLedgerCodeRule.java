package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedTaxReturnSlotAllowedLedgerCodeRule(List<String> allowed) implements CappedTaxReturnSlotRule {
    @Override
    public List<String> check(CappedTaxReturnSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLedgerCode()))) {
            return new ArrayList<>(List.of(String.format("ledger code %s is not allowed", item.getLedgerCode())));
        }
        return new ArrayList<>();
    }
}
