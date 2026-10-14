package com.acme.finance.regreport.validation.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationRuleViews {
    private ValidationRuleViews() {}

    public static ValidationRuleView toValidationRuleView(ValidationRule item) {
        return new ValidationRuleView(
                item.getCode(),
                item.getName(),
                item.getChecksum(),
                item.getCostCenter(),
                item.getInvoiceRef(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getBookingDate()),
                item.getTitle(),
                Integer.toString(item.getUpdatedAt()),
                Text.truncate(item.getCurrency(), 64),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationRuleView> toValidationRuleViews(List<ValidationRule> items) {
        List<ValidationRuleView> views = new ArrayList<>();
        for (ValidationRule item : items) {
            views.add(toValidationRuleView(item));
        }
        return views;
    }

    public static double sumValidationRuleView(ValidationRuleView view) {
        int parsedPriority = Integer.parseInt(view.priorityText());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedPriority + (double) parsedBookingDate + (double) parsedUpdatedAt;
    }
}
