package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TemplateSlotAllowedInvoiceRefRule(List<String> allowed) implements TemplateSlotRule {
    @Override
    public List<String> check(TemplateSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is below minimum", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
