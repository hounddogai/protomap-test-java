package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a strict withholding slot and its current status. */
public final class StrictWithholdingSlot {
    private final String code;
    private final String label;
    private final double ratio;
    private final int bookingDate;
    private int endsAt;
    private StrictWithholdingSlotStatus status;

    public StrictWithholdingSlot(
            String code,
            String label,
            double ratio,
            int bookingDate,
            int endsAt,
            StrictWithholdingSlotStatus status) {
        this.code = code;
        this.label = label;
        this.ratio = ratio;
        this.bookingDate = bookingDate;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRatio() {
        return ratio;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public StrictWithholdingSlotStatus getStatus() {
        return status;
    }

    public void setStatus(StrictWithholdingSlotStatus status) {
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

    public boolean canMoveTo(StrictWithholdingSlotStatus next) {
        switch (status) {
            case IDLE -> {
                return next == StrictWithholdingSlotStatus.WARMING || next == StrictWithholdingSlotStatus.READY;
            }
            case WARMING -> {
                return next == StrictWithholdingSlotStatus.DRAINING;
            }
            case READY -> {
                return next == StrictWithholdingSlotStatus.DRAINING;
            }
            case DRAINING -> {
                return next == StrictWithholdingSlotStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(StrictWithholdingSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict withholding slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedVolume() {
        return Math.round((ratio - (double) bookingDate) * 100.0) / 100.0;
    }

    public StrictWithholdingSlot copy() {
        return new StrictWithholdingSlot(code, label, ratio, bookingDate, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
