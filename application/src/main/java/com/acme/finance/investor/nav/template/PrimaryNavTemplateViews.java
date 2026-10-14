package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryNavTemplateViews {
    private PrimaryNavTemplateViews() {}

    public static PrimaryNavTemplateView toPrimaryNavTemplateView(PrimaryNavTemplate item) {
        return new PrimaryNavTemplateView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getGlAccount(), 40),
                item.getPhone(),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryNavTemplateView> toPrimaryNavTemplateViews(List<PrimaryNavTemplate> items) {
        List<PrimaryNavTemplateView> views = new ArrayList<>();
        for (PrimaryNavTemplate item : items) {
            views.add(toPrimaryNavTemplateView(item));
        }
        return views;
    }

    public static double sumPrimaryNavTemplateView(PrimaryNavTemplateView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
