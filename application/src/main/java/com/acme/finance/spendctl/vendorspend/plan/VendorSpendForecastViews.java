package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendForecastViews {
    private VendorSpendForecastViews() {}

    public static VendorSpendForecastView toVendorSpendForecastView(VendorSpendForecast item) {
        return new VendorSpendForecastView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getSegment(), 40),
                Text.truncate(item.getPhone(), 40),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendForecastView> toVendorSpendForecastViews(List<VendorSpendForecast> items) {
        List<VendorSpendForecastView> views = new ArrayList<>();
        for (VendorSpendForecast item : items) {
            views.add(toVendorSpendForecastView(item));
        }
        return views;
    }

    public static double sumVendorSpendForecastView(VendorSpendForecastView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        return parsedBudget;
    }
}
