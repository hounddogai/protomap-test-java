package com.acme.finance.regreport.validation.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationBundleViews {
    private ValidationBundleViews() {}

    public static ValidationBundleView toValidationBundleView(ValidationBundle item) {
        return new ValidationBundleView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getTitle(), 64),
                item.getSegment(),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getFiscalPeriod(), 64),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationBundleView> toValidationBundleViews(List<ValidationBundle> items) {
        List<ValidationBundleView> views = new ArrayList<>();
        for (ValidationBundle item : items) {
            views.add(toValidationBundleView(item));
        }
        return views;
    }

    public static double sumValidationBundleView(ValidationBundleView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedLimit + parsedRatio;
    }
}
