package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalTemplateViews {
    private RenewalTemplateViews() {}

    public static RenewalTemplateView toRenewalTemplateView(RenewalTemplate item) {
        return new RenewalTemplateView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                item.getGlAccount(),
                Text.truncate(item.getSource(), 64),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalTemplateView> toRenewalTemplateViews(List<RenewalTemplate> items) {
        List<RenewalTemplateView> views = new ArrayList<>();
        for (RenewalTemplate item : items) {
            views.add(toRenewalTemplateView(item));
        }
        return views;
    }

    public static double sumRenewalTemplateView(RenewalTemplateView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return parsedPrincipal;
    }
}
