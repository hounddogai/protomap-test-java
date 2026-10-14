package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationTemplateViews {
    private ValidationTemplateViews() {}

    public static ValidationTemplateView toValidationTemplateView(ValidationTemplate item) {
        return new ValidationTemplateView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                String.valueOf(item.isActive()),
                item.getChannel(),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getCreatedAt()),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationTemplateView> toValidationTemplateViews(List<ValidationTemplate> items) {
        List<ValidationTemplateView> views = new ArrayList<>();
        for (ValidationTemplate item : items) {
            views.add(toValidationTemplateView(item));
        }
        return views;
    }

    public static double sumValidationTemplateView(ValidationTemplateView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedCapacity + (double) parsedCreatedAt + parsedFloorValue;
    }
}
