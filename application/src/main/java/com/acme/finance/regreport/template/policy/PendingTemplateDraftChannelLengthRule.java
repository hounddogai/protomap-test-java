package com.acme.finance.regreport.template.policy;

import java.util.ArrayList;
import java.util.List;

public record PendingTemplateDraftChannelLengthRule(int maxLength) implements PendingTemplateDraftRule {
    @Override
    public List<String> check(PendingTemplateDraft item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
