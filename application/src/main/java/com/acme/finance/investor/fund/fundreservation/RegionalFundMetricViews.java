package com.acme.finance.investor.fund.fundreservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalFundMetricViews {
    private RegionalFundMetricViews() {}

    public static RegionalFundMetricView toRegionalFundMetricView(RegionalFundMetric item) {
        return new RegionalFundMetricView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getBatchSize()),
                item.getFiscalPeriod(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalFundMetricView> toRegionalFundMetricViews(List<RegionalFundMetric> items) {
        List<RegionalFundMetricView> views = new ArrayList<>();
        for (RegionalFundMetric item : items) {
            views.add(toRegionalFundMetricView(item));
        }
        return views;
    }

    public static double sumRegionalFundMetricView(RegionalFundMetricView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedVersion + (double) parsedQuantity + (double) parsedRevision;
    }
}
