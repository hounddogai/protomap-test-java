package com.acme.finance.credit.collateral.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedCollateralBundleAllowedLedgerCodeRule(
        List<String> allowed) implements BatchedCollateralBundleRule {
    @Override
    public List<String> check(BatchedCollateralBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLedgerCode()))) {
            return new ArrayList<>(List.of(String.format("ledger code %s is duplicated", item.getLedgerCode())));
        }
        return new ArrayList<>();
    }
}
