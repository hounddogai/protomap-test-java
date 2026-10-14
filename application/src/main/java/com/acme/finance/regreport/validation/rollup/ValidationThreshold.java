package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.text.Text;

/** The record of a validation threshold and its current status. */
public final class ValidationThreshold {
    private final String code;
    private final String label;
    private int revision;
    private final String channel;
    private final boolean pinned;
    private final String title;
    private final String unit;
    private final int quantity;
    private final int bookingDate;
    private final double principal;
    private ValidationThresholdStatus status;

    public ValidationThreshold(
            String code,
            String label,
            int revision,
            String channel,
            boolean pinned,
            String title,
            String unit,
            int quantity,
            int bookingDate,
            double principal,
            ValidationThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.channel = channel;
        this.pinned = pinned;
        this.title = title;
        this.unit = unit;
        this.quantity = quantity;
        this.bookingDate = bookingDate;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getChannel() {
        return channel;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getTitle() {
        return title;
    }

    public String getUnit() {
        return unit;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getPrincipal() {
        return principal;
    }

    public ValidationThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationThresholdStatus status) {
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

    public boolean canMoveTo(ValidationThresholdStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ValidationThresholdStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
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

    public void moveTo(ValidationThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "validation threshold", code);
    }

    public double projectedVolume() {
        return Math.round(((double) bookingDate + principal) * 100.0) / 100.0;
    }

    public ValidationThreshold copy() {
        return new ValidationThreshold(
                code,
                label,
                revision,
                channel,
                pinned,
                title,
                unit,
                quantity,
                bookingDate,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
