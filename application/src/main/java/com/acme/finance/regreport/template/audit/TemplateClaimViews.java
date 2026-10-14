package com.acme.finance.regreport.template.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateClaimViews {
    private TemplateClaimViews() {}

    public static TemplateClaimView toTemplateClaimView(TemplateClaim item) {
        return new TemplateClaimView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateClaimView> toTemplateClaimViews(List<TemplateClaim> items) {
        List<TemplateClaimView> views = new ArrayList<>();
        for (TemplateClaim item : items) {
            views.add(toTemplateClaimView(item));
        }
        return views;
    }

    public static double sumTemplateClaimView(TemplateClaimView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedWeight;
    }
}
