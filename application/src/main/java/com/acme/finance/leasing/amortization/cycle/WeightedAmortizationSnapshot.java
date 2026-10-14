package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.text.Text;

/** A weighted amortization snapshot. Its code is unique within a tenant. */
public final class WeightedAmortizationSnapshot {
    private final String code;
    private String name;
    private final int valueDate;
    private String country;
    private final boolean pinned;
    private WeightedAmortizationSnapshotStatus status;

    public WeightedAmortizationSnapshot(
            String code,
            String name,
            int valueDate,
            String country,
            boolean pinned,
            WeightedAmortizationSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.country = country;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public boolean isPinned() {
        return pinned;
    }

    public WeightedAmortizationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedAmortizationSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedAmortizationSnapshotStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == WeightedAmortizationSnapshotStatus.REVOKED || next == WeightedAmortizationSnapshotStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == WeightedAmortizationSnapshotStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(WeightedAmortizationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted amortization snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "weighted amortization snapshot", code);
    }

    public double measuredValue() {
        return (double) valueDate;
    }

    public WeightedAmortizationSnapshot copy() {
        return new WeightedAmortizationSnapshot(code, name, valueDate, country, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
