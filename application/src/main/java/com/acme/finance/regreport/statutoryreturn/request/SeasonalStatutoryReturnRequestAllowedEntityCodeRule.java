package com.acme.finance.regreport.statutoryreturn.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalStatutoryReturnRequestAllowedEntityCodeRule(
        List<String> allowed) implements SeasonalStatutoryReturnRequestRule {
    @Override
    public List<String> check(SeasonalStatutoryReturnRequest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is out of range", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
