package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TemplateAgreementAllowedCodeRule(List<String> allowed) implements TemplateAgreementRule {
    @Override
    public List<String> check(TemplateAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is inconsistent", item.getCode())));
        }
        return new ArrayList<>();
    }
}
