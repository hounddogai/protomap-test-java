package com.acme.finance.revrec.contract.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractCheckpointViews {
    private ContractCheckpointViews() {}

    public static ContractCheckpointView toContractCheckpointView(ContractCheckpoint item) {
        return new ContractCheckpointView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getExpiresAt()),
                item.getRegion(),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractCheckpointView> toContractCheckpointViews(List<ContractCheckpoint> items) {
        List<ContractCheckpointView> views = new ArrayList<>();
        for (ContractCheckpoint item : items) {
            views.add(toContractCheckpointView(item));
        }
        return views;
    }

    public static double sumContractCheckpointView(ContractCheckpointView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return (double) parsedExpiresAt + (double) parsedUpdatedAt + parsedFloorValue;
    }
}
