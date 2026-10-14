package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalFundRecordViews {
    private SeasonalFundRecordViews() {}

    public static SeasonalFundRecordView toSeasonalFundRecordView(SeasonalFundRecord item) {
        return new SeasonalFundRecordView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.valueOf(item.isPinned()),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalFundRecordView> toSeasonalFundRecordViews(List<SeasonalFundRecord> items) {
        List<SeasonalFundRecordView> views = new ArrayList<>();
        for (SeasonalFundRecord item : items) {
            views.add(toSeasonalFundRecordView(item));
        }
        return views;
    }

    public static double sumSeasonalFundRecordView(SeasonalFundRecordView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        return parsedRate + (double) parsedPriority + parsedApprovalLimit;
    }
}
