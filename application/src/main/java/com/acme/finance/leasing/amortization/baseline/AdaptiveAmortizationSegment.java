package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.text.Text;

/** A adaptive amortization segment as the amortization team keeps it. */
public final class AdaptiveAmortizationSegment {
    private final String code;
    private final String title;
    private final double maximum;
    private final int attempts;
    private final int windowDays;
    private final String phone;
    private AdaptiveAmortizationSegmentStatus status;

    public AdaptiveAmortizationSegment(
            String code,
            String title,
            double maximum,
            int attempts,
            int windowDays,
            String phone,
            AdaptiveAmortizationSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.maximum = maximum;
        this.attempts = attempts;
        this.windowDays = windowDays;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getPhone() {
        return phone;
    }

    public AdaptiveAmortizationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveAmortizationSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveAmortizationSegmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AdaptiveAmortizationSegmentStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveAmortizationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive amortization segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedTotal() {
        return Math.round((maximum - (double) attempts) * 100.0) / 100.0;
    }

    public AdaptiveAmortizationSegment copy() {
        return new AdaptiveAmortizationSegment(code, title, maximum, attempts, windowDays, phone, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
