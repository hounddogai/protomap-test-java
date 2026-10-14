package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.text.Text;

/** A rating window. Its code is unique within a tenant. */
public final class RatingWindow {
    private final String code;
    private final String label;
    private final String phone;
    private final double threshold;
    private final String category;
    private RatingWindowStatus status;

    public RatingWindow(
            String code,
            String label,
            String phone,
            double threshold,
            String category,
            RatingWindowStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.threshold = threshold;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getPhone() {
        return phone;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getCategory() {
        return category;
    }

    public RatingWindowStatus getStatus() {
        return status;
    }

    public void setStatus(RatingWindowStatus status) {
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

    public boolean canMoveTo(RatingWindowStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RatingWindowStatus.WARMING || next == RatingWindowStatus.READY;
            }
            case WARMING -> {
                return next == RatingWindowStatus.STOPPED;
            }
            case READY -> {
                return next == RatingWindowStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RatingWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "rating window", code);
    }

    public double measuredValue() {
        return threshold;
    }

    public RatingWindow copy() {
        return new RatingWindow(code, label, phone, threshold, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
