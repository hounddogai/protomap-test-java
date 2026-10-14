package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractSegmentViews {
    private ContractSegmentViews() {}

    public static ContractSegmentView toContractSegmentView(ContractSegment item) {
        return new ContractSegmentView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractSegmentView> toContractSegmentViews(List<ContractSegment> items) {
        List<ContractSegmentView> views = new ArrayList<>();
        for (ContractSegment item : items) {
            views.add(toContractSegmentView(item));
        }
        return views;
    }

    public static double sumContractSegmentView(ContractSegmentView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedScore + (double) parsedDurationMinutes + (double) parsedTenorDays;
    }
}
