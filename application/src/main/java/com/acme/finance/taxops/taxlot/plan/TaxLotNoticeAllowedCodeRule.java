package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxLotNoticeAllowedCodeRule(List<String> allowed) implements TaxLotNoticeRule {
    @Override
    public List<String> check(TaxLotNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
