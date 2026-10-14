package com.acme.finance.regreport.template.templatemanifest;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTemplateManifestCodeLengthRule(int maxLength) implements ScheduledTemplateManifestRule {
    @Override
    public List<String> check(ScheduledTemplateManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
