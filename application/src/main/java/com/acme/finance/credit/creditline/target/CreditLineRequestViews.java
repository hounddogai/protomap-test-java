package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineRequestViews {
    private CreditLineRequestViews() {}

    public static CreditLineRequestView toCreditLineRequestView(CreditLineRequest item) {
        return new CreditLineRequestView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineRequestView> toCreditLineRequestViews(List<CreditLineRequest> items) {
        List<CreditLineRequestView> views = new ArrayList<>();
        for (CreditLineRequest item : items) {
            views.add(toCreditLineRequestView(item));
        }
        return views;
    }

    public static double sumCreditLineRequestView(CreditLineRequestView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedCapacity + (double) parsedBatchSize + parsedExposure;
    }
}
