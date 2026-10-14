package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.text.Text;

/** One seasonal pool threshold, with what the planners need to act on it. */
public final class SeasonalPoolThreshold {
    private String code;
    private String name;
    private int revision;
    private final double discount;
    private final String unit;
    private final boolean visible;
    private String counterparty;
    private final int valueDate;
    private SeasonalPoolThresholdStatus status;

    public SeasonalPoolThreshold(
            String code,
            String name,
            int revision,
            double discount,
            String unit,
            boolean visible,
            String counterparty,
            int valueDate,
            SeasonalPoolThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.discount = discount;
        this.unit = unit;
        this.visible = visible;
        this.counterparty = counterparty;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getDiscount() {
        return discount;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getValueDate() {
        return valueDate;
    }

    public SeasonalPoolThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalPoolThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalPoolThresholdStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == SeasonalPoolThresholdStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == SeasonalPoolThresholdStatus.COMPLETED || next == SeasonalPoolThresholdStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == SeasonalPoolThresholdStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalPoolThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal pool threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "seasonal pool threshold", code);
    }

    public double netTotal() {
        return Math.round(((double) valueDate - (double) revision) * 100.0) / 100.0;
    }

    public SeasonalPoolThreshold copy() {
        return new SeasonalPoolThreshold(
                code,
                name,
                revision,
                discount,
                unit,
                visible,
                counterparty,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
