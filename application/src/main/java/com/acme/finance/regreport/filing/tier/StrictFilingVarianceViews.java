package com.acme.finance.regreport.filing.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictFilingVarianceViews {
    private StrictFilingVarianceViews() {}

    public static StrictFilingVarianceView toStrictFilingVarianceView(StrictFilingVariance item) {
        return new StrictFilingVarianceView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getAttempts()),
                item.getInvoiceRef(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictFilingVarianceView> toStrictFilingVarianceViews(List<StrictFilingVariance> items) {
        List<StrictFilingVarianceView> views = new ArrayList<>();
        for (StrictFilingVariance item : items) {
            views.add(toStrictFilingVarianceView(item));
        }
        return views;
    }

    public static double sumStrictFilingVarianceView(StrictFilingVarianceView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedAttempts + (double) parsedRevision + parsedScore;
    }
}
