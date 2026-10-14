package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveNexusSummaryViews {
    private AdaptiveNexusSummaryViews() {}

    public static AdaptiveNexusSummaryView toAdaptiveNexusSummaryView(AdaptiveNexusSummary item) {
        return new AdaptiveNexusSummaryView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getFiscalPeriod(), 64),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getCurrency(), 80),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveNexusSummaryView> toAdaptiveNexusSummaryViews(List<AdaptiveNexusSummary> items) {
        List<AdaptiveNexusSummaryView> views = new ArrayList<>();
        for (AdaptiveNexusSummary item : items) {
            views.add(toAdaptiveNexusSummaryView(item));
        }
        return views;
    }

    public static double sumAdaptiveNexusSummaryView(AdaptiveNexusSummaryView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedWeight + (double) parsedRevision + (double) parsedVersion;
    }
}
