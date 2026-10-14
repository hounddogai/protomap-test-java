package com.acme.finance.taxops.provision.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedProvisionWindowViews {
    private CappedProvisionWindowViews() {}

    public static CappedProvisionWindowView toCappedProvisionWindowView(CappedProvisionWindow item) {
        return new CappedProvisionWindowView(
                item.getCode(),
                item.getTitle(),
                item.getCategory(),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedProvisionWindowView> toCappedProvisionWindowViews(List<CappedProvisionWindow> items) {
        List<CappedProvisionWindowView> views = new ArrayList<>();
        for (CappedProvisionWindow item : items) {
            views.add(toCappedProvisionWindowView(item));
        }
        return views;
    }

    public static double sumCappedProvisionWindowView(CappedProvisionWindowView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedTenorDays + (double) parsedBatchSize + (double) parsedValueDate;
    }
}
