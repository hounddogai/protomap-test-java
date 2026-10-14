package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseOverrideViews {
    private LeaseOverrideViews() {}

    public static LeaseOverrideView toLeaseOverrideView(LeaseOverride item) {
        return new LeaseOverrideView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getCountry(), 40),
                item.getOwnerId(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseOverrideView> toLeaseOverrideViews(List<LeaseOverride> items) {
        List<LeaseOverrideView> views = new ArrayList<>();
        for (LeaseOverride item : items) {
            views.add(toLeaseOverrideView(item));
        }
        return views;
    }

    public static double sumLeaseOverrideView(LeaseOverrideView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedVersion + parsedInterestRate + (double) parsedBatchSize;
    }
}
