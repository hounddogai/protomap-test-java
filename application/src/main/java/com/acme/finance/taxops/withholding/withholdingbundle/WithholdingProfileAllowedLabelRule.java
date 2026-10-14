package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WithholdingProfileAllowedLabelRule(List<String> allowed) implements WithholdingProfileRule {
    @Override
    public List<String> check(WithholdingProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is too long", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
