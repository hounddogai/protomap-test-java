package com.acme.finance.revrec.performanceobligation.allocation;

import com.acme.finance.kit.text.Text;

/** A batched performance obligation exception as the performance obligation team keeps it. */
public final class BatchedPerformanceObligationException {
    private final String code;
    private final String name;
    private int version;
    private final double budget;
    private final int bookingDate;
    private int createdAt;
    private final double fxRate;
    private BatchedPerformanceObligationExceptionStatus status;

    public BatchedPerformanceObligationException(
            String code,
            String name,
            int version,
            double budget,
            int bookingDate,
            int createdAt,
            double fxRate,
            BatchedPerformanceObligationExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.budget = budget;
        this.bookingDate = bookingDate;
        this.createdAt = createdAt;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getBudget() {
        return budget;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public BatchedPerformanceObligationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPerformanceObligationExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedPerformanceObligationExceptionStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == BatchedPerformanceObligationExceptionStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == BatchedPerformanceObligationExceptionStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(BatchedPerformanceObligationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched performance obligation exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "batched performance obligation exception", code);
    }

    public double projectedValue() {
        return Math.round(((double) bookingDate - (double) createdAt) * 100.0) / 100.0;
    }

    public BatchedPerformanceObligationException copy() {
        return new BatchedPerformanceObligationException(
                code,
                name,
                version,
                budget,
                bookingDate,
                createdAt,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
