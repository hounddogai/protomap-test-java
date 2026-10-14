package com.acme.finance.regreport.template.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TemplateWindowAllowedPhoneRule(List<String> allowed) implements TemplateWindowRule {
    @Override
    public List<String> check(TemplateWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is out of range", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
