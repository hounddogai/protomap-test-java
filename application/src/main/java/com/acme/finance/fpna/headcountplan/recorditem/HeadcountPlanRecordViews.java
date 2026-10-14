package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanRecordViews {
    private HeadcountPlanRecordViews() {}

    public static HeadcountPlanRecordView toHeadcountPlanRecordView(HeadcountPlanRecord item) {
        return new HeadcountPlanRecordView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getCounterparty(), 64),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanRecordView> toHeadcountPlanRecordViews(List<HeadcountPlanRecord> items) {
        List<HeadcountPlanRecordView> views = new ArrayList<>();
        for (HeadcountPlanRecord item : items) {
            views.add(toHeadcountPlanRecordView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanRecordView(HeadcountPlanRecordView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedBudget + parsedInterestRate + (double) parsedTenorDays;
    }
}
