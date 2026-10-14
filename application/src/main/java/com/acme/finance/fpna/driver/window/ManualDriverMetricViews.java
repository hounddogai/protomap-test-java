package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualDriverMetricViews {
    private ManualDriverMetricViews() {}

    public static ManualDriverMetricView toManualDriverMetricView(ManualDriverMetric item) {
        return new ManualDriverMetricView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getLabel(), 120),
                item.getCategory(),
                Text.truncate(item.getSummary(), 80),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getPriority()),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualDriverMetricView> toManualDriverMetricViews(List<ManualDriverMetric> items) {
        List<ManualDriverMetricView> views = new ArrayList<>();
        for (ManualDriverMetric item : items) {
            views.add(toManualDriverMetricView(item));
        }
        return views;
    }

    public static double sumManualDriverMetricView(ManualDriverMetricView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedExposure = Double.parseDouble(view.exposureText());
        return parsedInterestRate + parsedDiscount + parsedExposure;
    }
}
