package com.acme.finance.taxops.taxlot.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultTaxLotMappingViews {
    private DefaultTaxLotMappingViews() {}

    public static DefaultTaxLotMappingView toDefaultTaxLotMappingView(DefaultTaxLotMapping item) {
        return new DefaultTaxLotMappingView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.isActive()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultTaxLotMappingView> toDefaultTaxLotMappingViews(List<DefaultTaxLotMapping> items) {
        List<DefaultTaxLotMappingView> views = new ArrayList<>();
        for (DefaultTaxLotMapping item : items) {
            views.add(toDefaultTaxLotMappingView(item));
        }
        return views;
    }

    public static double sumDefaultTaxLotMappingView(DefaultTaxLotMappingView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedRate = Double.parseDouble(view.rateText());
        double parsedRatio = Double.parseDouble(view.ratioText());
        return parsedBudget + parsedRate + parsedRatio;
    }
}
