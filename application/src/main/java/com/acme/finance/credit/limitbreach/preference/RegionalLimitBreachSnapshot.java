package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.text.Text;

/** A regional limit breach snapshot as the limit breach team keeps it. */
public final class RegionalLimitBreachSnapshot {
    private final String code;
    private final String label;
    private final String source;
    private int updatedAt;
    private final double fxRate;
    private final int limit;
    private final double rate;
    private final double budget;
    private final double discount;
    private RegionalLimitBreachSnapshotStatus status;

    public RegionalLimitBreachSnapshot(
            String code,
            String label,
            String source,
            int updatedAt,
            double fxRate,
            int limit,
            double rate,
            double budget,
            double discount,
            RegionalLimitBreachSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.updatedAt = updatedAt;
        this.fxRate = fxRate;
        this.limit = limit;
        this.rate = rate;
        this.budget = budget;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getLimit() {
        return limit;
    }

    public double getRate() {
        return rate;
    }

    public double getBudget() {
        return budget;
    }

    public double getDiscount() {
        return discount;
    }

    public RegionalLimitBreachSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalLimitBreachSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalLimitBreachSnapshotStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RegionalLimitBreachSnapshotStatus.SUSPENDED || next == RegionalLimitBreachSnapshotStatus.CLOSED;
            }
            case PENDING -> {
                return next == RegionalLimitBreachSnapshotStatus.ACTIVE || next == RegionalLimitBreachSnapshotStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalLimitBreachSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional limit breach snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "regional limit breach snapshot", code);
    }

    public double projectedVolume() {
        return Math.round(discount * (double) limit * 100.0) / 100.0;
    }

    public RegionalLimitBreachSnapshot copy() {
        return new RegionalLimitBreachSnapshot(
                code,
                label,
                source,
                updatedAt,
                fxRate,
                limit,
                rate,
                budget,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
