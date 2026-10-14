package com.acme.finance.regreport.template.draft;

import java.util.ArrayList;
import java.util.List;

public record TemplateDraftChannelLengthRule(int maxLength) implements TemplateDraftRule {
    @Override
    public List<String> check(TemplateDraft item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
