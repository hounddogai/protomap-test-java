package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedPurchaseCardAdjustmentAllowedChecksumRule(
        List<String> allowed) implements BatchedPurchaseCardAdjustmentRule {
    @Override
    public List<String> check(BatchedPurchaseCardAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChecksum()))) {
            return new ArrayList<>(List.of(String.format("checksum %s is duplicated", item.getChecksum())));
        }
        return new ArrayList<>();
    }
}
