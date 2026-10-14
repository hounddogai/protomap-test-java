package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnRequestAllowedCodeRule(List<String> allowed) implements StatutoryReturnRequestRule {
    @Override
    public List<String> check(StatutoryReturnRequest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is missing", item.getCode())));
        }
        return new ArrayList<>();
    }
}
