package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptNoticeViews {
    private ReceiptNoticeViews() {}

    public static ReceiptNoticeView toReceiptNoticeView(ReceiptNotice item) {
        return new ReceiptNoticeView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                Text.truncate(item.getCounterparty(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getLocale(),
                Text.truncate(item.getContactEmail(), 80),
                item.getChannel(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReceiptNoticeView> toReceiptNoticeViews(List<ReceiptNotice> items) {
        List<ReceiptNoticeView> views = new ArrayList<>();
        for (ReceiptNotice item : items) {
            views.add(toReceiptNoticeView(item));
        }
        return views;
    }

    public static double sumReceiptNoticeView(ReceiptNoticeView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return parsedRatio + (double) parsedPriority + (double) parsedGraceDays;
    }
}
