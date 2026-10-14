package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.text.Text;

/** A variance rollup. Its code is unique within a tenant. */
public final class VarianceRollup {
    private final String code;
    private final String label;
    private final String fiscalPeriod;
    private final int windowDays;
    private final boolean visible;
    private final double maximum;
    private final String notes;
    private final int attempts;
    private final int quantity;
    private final String costCenter;
    private final int valueDate;
    private VarianceRollupStatus status;

    public VarianceRollup(
            String code,
            String label,
            String fiscalPeriod,
            int windowDays,
            boolean visible,
            double maximum,
            String notes,
            int attempts,
            int quantity,
            String costCenter,
            int valueDate,
            VarianceRollupStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.windowDays = windowDays;
        this.visible = visible;
        this.maximum = maximum;
        this.notes = notes;
        this.attempts = attempts;
        this.quantity = quantity;
        this.costCenter = costCenter;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getNotes() {
        return notes;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getValueDate() {
        return valueDate;
    }

    public VarianceRollupStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VarianceRollupStatus next) {
        switch (status) {
            case NEW -> {
                return next == VarianceRollupStatus.DONE;
            }
            case QUEUED -> {
                return next == VarianceRollupStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(VarianceRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "variance rollup", code);
    }

    public double effectiveExposure() {
        return Math.round((double) quantity * (double) attempts * 100.0) / 100.0;
    }

    public VarianceRollup copy() {
        return new VarianceRollup(
                code,
                label,
                fiscalPeriod,
                windowDays,
                visible,
                maximum,
                notes,
                attempts,
                quantity,
                costCenter,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
