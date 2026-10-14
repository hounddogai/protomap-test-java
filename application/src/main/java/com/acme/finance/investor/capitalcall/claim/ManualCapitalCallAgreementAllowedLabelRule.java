package com.acme.finance.investor.capitalcall.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualCapitalCallAgreementAllowedLabelRule(
        List<String> allowed) implements ManualCapitalCallAgreementRule {
    @Override
    public List<String> check(ManualCapitalCallAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is duplicated", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
