package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredPurchaseCardExceptionAllowedChecksumRule(
        List<String> allowed) implements TieredPurchaseCardExceptionRule {
    @Override
    public List<String> check(TieredPurchaseCardException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChecksum()))) {
            return new ArrayList<>(List.of(String.format("checksum %s is not allowed", item.getChecksum())));
        }
        return new ArrayList<>();
    }
}
