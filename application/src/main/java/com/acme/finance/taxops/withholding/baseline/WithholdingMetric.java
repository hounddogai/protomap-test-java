package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.text.Text;

/** A withholding metric. Its code is unique within a tenant. */
public final class WithholdingMetric {
    private String code;
    private final String name;
    private int bookingDate;
    private final double score;
    private int createdAt;
    private int updatedAt;
    private final double minimum;
    private final int attempts;
    private WithholdingMetricStatus status;

    public WithholdingMetric(
            String code,
            String name,
            int bookingDate,
            double score,
            int createdAt,
            int updatedAt,
            double minimum,
            int attempts,
            WithholdingMetricStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.score = score;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.minimum = minimum;
        this.attempts = attempts;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public double getScore() {
        return score;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getAttempts() {
        return attempts;
    }

    public WithholdingMetricStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WithholdingMetricStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == WithholdingMetricStatus.RESOLVED || next == WithholdingMetricStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WithholdingMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveTotal() {
        return Math.round(((double) createdAt - minimum) * 100.0) / 100.0;
    }

    public WithholdingMetric copy() {
        return new WithholdingMetric(code, name, bookingDate, score, createdAt, updatedAt, minimum, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
