package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackProvisionRecordViews {
    private FallbackProvisionRecordViews() {}

    public static FallbackProvisionRecordView toFallbackProvisionRecordView(FallbackProvisionRecord item) {
        return new FallbackProvisionRecordView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getQuantity()),
                item.getSource(),
                Integer.toString(item.getLimit()),
                item.getRegion(),
                String.valueOf(item.isActive()),
                String.valueOf(item.isApproved()),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackProvisionRecordView> toFallbackProvisionRecordViews(List<FallbackProvisionRecord> items) {
        List<FallbackProvisionRecordView> views = new ArrayList<>();
        for (FallbackProvisionRecord item : items) {
            views.add(toFallbackProvisionRecordView(item));
        }
        return views;
    }

    public static double sumFallbackProvisionRecordView(FallbackProvisionRecordView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedLimit = Integer.parseInt(view.limitText());
        return parsedAmount + (double) parsedQuantity + (double) parsedLimit;
    }
}
