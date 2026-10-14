package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.text.Text;

/** A standalone price assignment as the standalone price team keeps it. */
public final class StandalonePriceAssignment {
    private final String code;
    private final String label;
    private String fiscalPeriod;
    private int quantity;
    private final String segment;
    private final String externalRef;
    private final double maximum;
    private StandalonePriceAssignmentStatus status;

    public StandalonePriceAssignment(
            String code,
            String label,
            String fiscalPeriod,
            int quantity,
            String segment,
            String externalRef,
            double maximum,
            StandalonePriceAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.quantity = quantity;
        this.segment = segment;
        this.externalRef = externalRef;
        this.maximum = maximum;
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

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getSegment() {
        return segment;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getMaximum() {
        return maximum;
    }

    public StandalonePriceAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceAssignmentStatus status) {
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

    public boolean canMoveTo(StandalonePriceAssignmentStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == StandalonePriceAssignmentStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == StandalonePriceAssignmentStatus.COMPLETED || next == StandalonePriceAssignmentStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == StandalonePriceAssignmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "standalone price assignment", code);
    }

    public double adjustedExposure() {
        return Math.round((double) quantity * maximum * 100.0) / 100.0;
    }

    public StandalonePriceAssignment copy() {
        return new StandalonePriceAssignment(
                code,
                label,
                fiscalPeriod,
                quantity,
                segment,
                externalRef,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
