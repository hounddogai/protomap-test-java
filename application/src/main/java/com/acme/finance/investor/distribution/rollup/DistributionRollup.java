package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.kit.text.Text;

/** One distribution rollup, with what the planners need to act on it. */
public final class DistributionRollup {
    private String code;
    private final String label;
    private double fxRate;
    private int sequence;
    private String source;
    private final int bookingDate;
    private double weight;
    private final boolean visible;
    private final int quantity;
    private final int valueDate;
    private DistributionRollupStatus status;

    public DistributionRollup(
            String code,
            String label,
            double fxRate,
            int sequence,
            String source,
            int bookingDate,
            double weight,
            boolean visible,
            int quantity,
            int valueDate,
            DistributionRollupStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.sequence = sequence;
        this.source = source;
        this.bookingDate = bookingDate;
        this.weight = weight;
        this.visible = visible;
        this.quantity = quantity;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getValueDate() {
        return valueDate;
    }

    public DistributionRollupStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionRollupStatus status) {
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

    public boolean canMoveTo(DistributionRollupStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == DistributionRollupStatus.COMPLETED || next == DistributionRollupStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DistributionRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "distribution rollup", code);
    }

    public double weightedTotal() {
        return Math.round(fxRate * (double) quantity * 100.0) / 100.0;
    }

    public DistributionRollup copy() {
        return new DistributionRollup(
                code,
                label,
                fxRate,
                sequence,
                source,
                bookingDate,
                weight,
                visible,
                quantity,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
