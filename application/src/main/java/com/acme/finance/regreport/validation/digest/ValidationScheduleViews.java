package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationScheduleViews {
    private ValidationScheduleViews() {}

    public static ValidationScheduleView toValidationScheduleView(ValidationSchedule item) {
        return new ValidationScheduleView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getRegion(),
                item.getCounterparty(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationScheduleView> toValidationScheduleViews(List<ValidationSchedule> items) {
        List<ValidationScheduleView> views = new ArrayList<>();
        for (ValidationSchedule item : items) {
            views.add(toValidationScheduleView(item));
        }
        return views;
    }

    public static double sumValidationScheduleView(ValidationScheduleView view) {
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return parsedFxRate + (double) parsedGraceDays + (double) parsedExpiresAt;
    }
}
