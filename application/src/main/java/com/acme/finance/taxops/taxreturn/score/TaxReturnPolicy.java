package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.text.Text;

/** A tax return policy as the tax return team keeps it. */
public final class TaxReturnPolicy {
    private String code;
    private String title;
    private final double weight;
    private final boolean pinned;
    private String segment;
    private final int bookingDate;
    private TaxReturnPolicyStatus status;

    public TaxReturnPolicy(
            String code,
            String title,
            double weight,
            boolean pinned,
            String segment,
            int bookingDate,
            TaxReturnPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.pinned = pinned;
        this.segment = segment;
        this.bookingDate = bookingDate;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public TaxReturnPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnPolicyStatus status) {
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

    public boolean canMoveTo(TaxReturnPolicyStatus next) {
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
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == TaxReturnPolicyStatus.COMPLETED || next == TaxReturnPolicyStatus.CANCELLED;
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

    public void moveTo(TaxReturnPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedVolume() {
        return Math.round((double) bookingDate * weight * 100.0) / 100.0;
    }

    public TaxReturnPolicy copy() {
        return new TaxReturnPolicy(code, title, weight, pinned, segment, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
