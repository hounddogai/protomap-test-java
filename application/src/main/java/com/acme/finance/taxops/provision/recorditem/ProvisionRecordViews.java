package com.acme.finance.taxops.provision.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionRecordViews {
    private ProvisionRecordViews() {}

    public static ProvisionRecordView toProvisionRecordView(ProvisionRecord item) {
        return new ProvisionRecordView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionRecordView> toProvisionRecordViews(List<ProvisionRecord> items) {
        List<ProvisionRecordView> views = new ArrayList<>();
        for (ProvisionRecord item : items) {
            views.add(toProvisionRecordView(item));
        }
        return views;
    }

    public static double sumProvisionRecordView(ProvisionRecordView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedDiscount + parsedCeiling + (double) parsedRetries;
    }
}
