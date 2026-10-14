package com.acme.finance.taxops.filing.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FilingRequestAllowedContactEmailRule(List<String> allowed) implements FilingRequestRule {
    @Override
    public List<String> check(FilingRequest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is duplicated", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
