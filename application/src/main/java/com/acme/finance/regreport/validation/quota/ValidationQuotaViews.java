package com.acme.finance.regreport.validation.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationQuotaViews {
    private ValidationQuotaViews() {}

    public static ValidationQuotaView toValidationQuotaView(ValidationQuota item) {
        return new ValidationQuotaView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getExpiresAt()),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationQuotaView> toValidationQuotaViews(List<ValidationQuota> items) {
        List<ValidationQuotaView> views = new ArrayList<>();
        for (ValidationQuota item : items) {
            views.add(toValidationQuotaView(item));
        }
        return views;
    }

    public static double sumValidationQuotaView(ValidationQuotaView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return (double) parsedTenorDays + parsedFloorValue + (double) parsedGraceDays;
    }
}
