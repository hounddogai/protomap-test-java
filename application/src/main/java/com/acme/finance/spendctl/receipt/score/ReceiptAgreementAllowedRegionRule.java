package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReceiptAgreementAllowedRegionRule(List<String> allowed) implements ReceiptAgreementRule {
    @Override
    public List<String> check(ReceiptAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is above maximum", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
