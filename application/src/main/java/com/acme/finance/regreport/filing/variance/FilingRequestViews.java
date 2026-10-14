package com.acme.finance.regreport.filing.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingRequestViews {
    private FilingRequestViews() {}

    public static FilingRequestView toFilingRequestView(FilingRequest item) {
        return new FilingRequestView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getValueDate()),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingRequestView> toFilingRequestViews(List<FilingRequest> items) {
        List<FilingRequestView> views = new ArrayList<>();
        for (FilingRequest item : items) {
            views.add(toFilingRequestView(item));
        }
        return views;
    }

    public static double sumFilingRequestView(FilingRequestView view) {
        double parsedDiscount = Double.parseDouble(view.discountText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedDiscount + (double) parsedValueDate + parsedTaxRate;
    }
}
