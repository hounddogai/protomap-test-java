package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.text.Text;

/** A tax lot threshold as the tax lot team keeps it. */
public final class TaxLotThreshold {
    private final String code;
    private final String label;
    private final boolean active;
    private final double ceiling;
    private final int priority;
    private TaxLotThresholdStatus status;

    public TaxLotThreshold(
            String code,
            String label,
            boolean active,
            double ceiling,
            int priority,
            TaxLotThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.ceiling = ceiling;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isActive() {
        return active;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getPriority() {
        return priority;
    }

    public TaxLotThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotThresholdStatus status) {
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

    public boolean canMoveTo(TaxLotThresholdStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == TaxLotThresholdStatus.ACTIVE || next == TaxLotThresholdStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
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

    public void moveTo(TaxLotThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "tax lot threshold", code);
    }

    public double projectedExposure() {
        return Math.round((ceiling - (double) priority) * 100.0) / 100.0;
    }

    public TaxLotThreshold copy() {
        return new TaxLotThreshold(code, label, active, ceiling, priority, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
