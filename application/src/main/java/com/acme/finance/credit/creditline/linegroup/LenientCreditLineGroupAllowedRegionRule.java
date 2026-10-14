package com.acme.finance.credit.creditline.linegroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientCreditLineGroupAllowedRegionRule(List<String> allowed) implements LenientCreditLineGroupRule {
    @Override
    public List<String> check(LenientCreditLineGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is too long", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
