package com.acme.finance.regreport.filing.score;

import java.util.ArrayList;
import java.util.List;

public record FilingDraftRequiredChannelRule(String message) implements FilingDraftRule {
    @Override
    public List<String> check(FilingDraft item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
