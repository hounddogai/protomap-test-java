package com.acme.finance.regreport.template.templatenotice;

import java.util.ArrayList;
import java.util.List;

public record PrimaryTemplateNoticeCodeLengthRule(int maxLength) implements PrimaryTemplateNoticeRule {
    @Override
    public List<String> check(PrimaryTemplateNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
