package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackNavTemplateViews {
    private FallbackNavTemplateViews() {}

    public static FallbackNavTemplateView toFallbackNavTemplateView(FallbackNavTemplate item) {
        return new FallbackNavTemplateView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Text.truncate(item.getCurrency(), 120),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getEntityCode(),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackNavTemplateView> toFallbackNavTemplateViews(List<FallbackNavTemplate> items) {
        List<FallbackNavTemplateView> views = new ArrayList<>();
        for (FallbackNavTemplate item : items) {
            views.add(toFallbackNavTemplateView(item));
        }
        return views;
    }

    public static double sumFallbackNavTemplateView(FallbackNavTemplateView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedSequence = Integer.parseInt(view.sequence());
        return parsedRate + (double) parsedSequence;
    }
}
