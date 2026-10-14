package com.acme.finance.investor.fund.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualFundMappingViews {
    private ManualFundMappingViews() {}

    public static ManualFundMappingView toManualFundMappingView(ManualFundMapping item) {
        return new ManualFundMappingView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getInvoiceRef(),
                String.valueOf(item.isArchived()),
                item.getEntityCode(),
                Text.truncate(item.getSummary(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualFundMappingView> toManualFundMappingViews(List<ManualFundMapping> items) {
        List<ManualFundMappingView> views = new ArrayList<>();
        for (ManualFundMapping item : items) {
            views.add(toManualFundMappingView(item));
        }
        return views;
    }

    public static double sumManualFundMappingView(ManualFundMappingView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
