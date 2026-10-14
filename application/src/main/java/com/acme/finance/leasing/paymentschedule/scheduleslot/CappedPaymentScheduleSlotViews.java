package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedPaymentScheduleSlotViews {
    private CappedPaymentScheduleSlotViews() {}

    public static CappedPaymentScheduleSlotView toCappedPaymentScheduleSlotView(CappedPaymentScheduleSlot item) {
        return new CappedPaymentScheduleSlotView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedPaymentScheduleSlotView> toCappedPaymentScheduleSlotViews(List<CappedPaymentScheduleSlot> items) {
        List<CappedPaymentScheduleSlotView> views = new ArrayList<>();
        for (CappedPaymentScheduleSlot item : items) {
            views.add(toCappedPaymentScheduleSlotView(item));
        }
        return views;
    }

    public static double sumCappedPaymentScheduleSlotView(CappedPaymentScheduleSlotView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedInterestRate + (double) parsedRevision;
    }
}
