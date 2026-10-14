package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateDigestViews {
    private TemplateDigestViews() {}

    public static TemplateDigestView toTemplateDigestView(TemplateDigest item) {
        return new TemplateDigestView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getBookingDate()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateDigestView> toTemplateDigestViews(List<TemplateDigest> items) {
        List<TemplateDigestView> views = new ArrayList<>();
        for (TemplateDigest item : items) {
            views.add(toTemplateDigestView(item));
        }
        return views;
    }

    public static double sumTemplateDigestView(TemplateDigestView view) {
        double parsedCost = Double.parseDouble(view.cost());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedCost + (double) parsedBookingDate;
    }
}
