package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationDraftViews {
    private ValidationDraftViews() {}

    public static ValidationDraftView toValidationDraftView(ValidationDraft item) {
        return new ValidationDraftView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 80),
                item.getOwnerId(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getCostCenter(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getLabel(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationDraftView> toValidationDraftViews(List<ValidationDraft> items) {
        List<ValidationDraftView> views = new ArrayList<>();
        for (ValidationDraft item : items) {
            views.add(toValidationDraftView(item));
        }
        return views;
    }

    public static double sumValidationDraftView(ValidationDraftView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedGraceDays + parsedInterestRate + (double) parsedBookingDate;
    }
}
