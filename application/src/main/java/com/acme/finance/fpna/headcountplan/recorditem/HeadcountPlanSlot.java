package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.text.Text;

/** One headcount plan slot, with what the planners need to act on it. */
public final class HeadcountPlanSlot {
    private final String code;
    private String title;
    private final String costCenter;
    private final boolean pinned;
    private final double ratio;
    private final double minimum;
    private final boolean visible;
    private final String ownerId;
    private int bookingDate;
    private final String segment;
    private HeadcountPlanSlotStatus status;

    public HeadcountPlanSlot(
            String code,
            String title,
            String costCenter,
            boolean pinned,
            double ratio,
            double minimum,
            boolean visible,
            String ownerId,
            int bookingDate,
            String segment,
            HeadcountPlanSlotStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.pinned = pinned;
        this.ratio = ratio;
        this.minimum = minimum;
        this.visible = visible;
        this.ownerId = ownerId;
        this.bookingDate = bookingDate;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getRatio() {
        return ratio;
    }

    public double getMinimum() {
        return minimum;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getSegment() {
        return segment;
    }

    public HeadcountPlanSlotStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanSlotStatus status) {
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

    public boolean canMoveTo(HeadcountPlanSlotStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == HeadcountPlanSlotStatus.PENDING || next == HeadcountPlanSlotStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == HeadcountPlanSlotStatus.SUSPENDED || next == HeadcountPlanSlotStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == HeadcountPlanSlotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netValue() {
        return Math.round(((double) bookingDate + minimum) * 100.0) / 100.0;
    }

    public HeadcountPlanSlot copy() {
        return new HeadcountPlanSlot(
                code,
                title,
                costCenter,
                pinned,
                ratio,
                minimum,
                visible,
                ownerId,
                bookingDate,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
