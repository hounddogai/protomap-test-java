package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineBatchViews {
    private CreditLineBatchViews() {}

    public static CreditLineBatchView toCreditLineBatchView(CreditLineBatch item) {
        return new CreditLineBatchView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineBatchView> toCreditLineBatchViews(List<CreditLineBatch> items) {
        List<CreditLineBatchView> views = new ArrayList<>();
        for (CreditLineBatch item : items) {
            views.add(toCreditLineBatchView(item));
        }
        return views;
    }

    public static double sumCreditLineBatchView(CreditLineBatchView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return (double) parsedCapacity + parsedThreshold + parsedMinimum;
    }
}
