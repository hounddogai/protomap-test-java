package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WithholdingAgreementAllowedCategoryRule(List<String> allowed) implements WithholdingAgreementRule {
    @Override
    public List<String> check(WithholdingAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is too long", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
