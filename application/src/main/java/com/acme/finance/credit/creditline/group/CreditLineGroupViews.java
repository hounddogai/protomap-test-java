package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineGroupViews {
    private CreditLineGroupViews() {}

    public static CreditLineGroupView toCreditLineGroupView(CreditLineGroup item) {
        return new CreditLineGroupView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                Text.truncate(item.getOwnerId(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getDescription(),
                Text.truncate(item.getInvoiceRef(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineGroupView> toCreditLineGroupViews(List<CreditLineGroup> items) {
        List<CreditLineGroupView> views = new ArrayList<>();
        for (CreditLineGroup item : items) {
            views.add(toCreditLineGroupView(item));
        }
        return views;
    }

    public static double sumCreditLineGroupView(CreditLineGroupView view) {
        double parsedMaximum = Double.parseDouble(view.maximumText());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedMaximum + parsedTaxRate + parsedCeiling;
    }
}
