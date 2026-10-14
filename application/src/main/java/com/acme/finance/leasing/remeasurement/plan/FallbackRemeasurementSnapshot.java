package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.text.Text;

/** A fallback remeasurement snapshot as the remeasurement team keeps it. */
public final class FallbackRemeasurementSnapshot {
    private String code;
    private final String title;
    private final double minimum;
    private int tenorDays;
    private final double amount;
    private String country;
    private final double weight;
    private String counterparty;
    private FallbackRemeasurementSnapshotStatus status;

    public FallbackRemeasurementSnapshot(
            String code,
            String title,
            double minimum,
            int tenorDays,
            double amount,
            String country,
            double weight,
            String counterparty,
            FallbackRemeasurementSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.minimum = minimum;
        this.tenorDays = tenorDays;
        this.amount = amount;
        this.country = country;
        this.weight = weight;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public double getAmount() {
        return amount;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getWeight() {
        return weight;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public FallbackRemeasurementSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackRemeasurementSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackRemeasurementSnapshotStatus next) {
        switch (status) {
            case IDLE -> {
                return next == FallbackRemeasurementSnapshotStatus.DRAINING;
            }
            case WARMING -> {
                return next == FallbackRemeasurementSnapshotStatus.READY;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == FallbackRemeasurementSnapshotStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(FallbackRemeasurementSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback remeasurement snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedTotal() {
        return Math.round(minimum * weight * 100.0) / 100.0;
    }

    public FallbackRemeasurementSnapshot copy() {
        return new FallbackRemeasurementSnapshot(
                code,
                title,
                minimum,
                tenorDays,
                amount,
                country,
                weight,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
