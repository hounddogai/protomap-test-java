package com.acme.finance.revrec.contract.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractCycleViews {
    private ContractCycleViews() {}

    public static ContractCycleView toContractCycleView(ContractCycle item) {
        return new ContractCycleView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getSequence()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractCycleView> toContractCycleViews(List<ContractCycle> items) {
        List<ContractCycleView> views = new ArrayList<>();
        for (ContractCycle item : items) {
            views.add(toContractCycleView(item));
        }
        return views;
    }

    public static double sumContractCycleView(ContractCycleView view) {
        int parsedSequence = Integer.parseInt(view.sequenceText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedSequence + (double) parsedWindowDays + (double) parsedDurationMinutes;
    }
}
