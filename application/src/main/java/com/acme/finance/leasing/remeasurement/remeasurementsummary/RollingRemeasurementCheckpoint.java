package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.text.Text;

/** One rolling remeasurement checkpoint, with what the planners need to act on it. */
public final class RollingRemeasurementCheckpoint {
    private final String code;
    private final String title;
    private final double maximum;
    private final String externalRef;
    private final double amount;
    private final double margin;
    private RollingRemeasurementCheckpointStatus status;

    public RollingRemeasurementCheckpoint(
            String code,
            String title,
            double maximum,
            String externalRef,
            double amount,
            double margin,
            RollingRemeasurementCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.maximum = maximum;
        this.externalRef = externalRef;
        this.amount = amount;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getAmount() {
        return amount;
    }

    public double getMargin() {
        return margin;
    }

    public RollingRemeasurementCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(RollingRemeasurementCheckpointStatus status) {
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

    public boolean canMoveTo(RollingRemeasurementCheckpointStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RollingRemeasurementCheckpointStatus.GRANTED || next == RollingRemeasurementCheckpointStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == RollingRemeasurementCheckpointStatus.REVOKED || next == RollingRemeasurementCheckpointStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingRemeasurementCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling remeasurement checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedValue() {
        return Math.round((amount - margin) * 100.0) / 100.0;
    }

    public RollingRemeasurementCheckpoint copy() {
        return new RollingRemeasurementCheckpoint(code, title, maximum, externalRef, amount, margin, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
