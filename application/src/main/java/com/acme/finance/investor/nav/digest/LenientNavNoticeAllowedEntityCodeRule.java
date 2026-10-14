package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientNavNoticeAllowedEntityCodeRule(List<String> allowed) implements LenientNavNoticeRule {
    @Override
    public List<String> check(LenientNavNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is out of range", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
