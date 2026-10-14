package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.kit.text.Text;

/** A strict performance obligation plan as the performance obligation team keeps it. */
public final class StrictPerformanceObligationPlan {
    private String code;
    private String title;
    private double amount;
    private final String unit;
    private double score;
    private final double fxRate;
    private final int graceDays;
    private String invoiceRef;
    private final int bookingDate;
    private StrictPerformanceObligationPlanStatus status;

    public StrictPerformanceObligationPlan(
            String code,
            String title,
            double amount,
            String unit,
            double score,
            double fxRate,
            int graceDays,
            String invoiceRef,
            int bookingDate,
            StrictPerformanceObligationPlanStatus status) {
        this.code = code;
        this.title = title;
        this.amount = amount;
        this.unit = unit;
        this.score = score;
        this.fxRate = fxRate;
        this.graceDays = graceDays;
        this.invoiceRef = invoiceRef;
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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getUnit() {
        return unit;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public StrictPerformanceObligationPlanStatus getStatus() {
        return status;
    }

    public void setStatus(StrictPerformanceObligationPlanStatus status) {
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

    public boolean canMoveTo(StrictPerformanceObligationPlanStatus next) {
        switch (status) {
            case NEW -> {
                return next == StrictPerformanceObligationPlanStatus.DONE;
            }
            case QUEUED -> {
                return next == StrictPerformanceObligationPlanStatus.RUNNING || next == StrictPerformanceObligationPlanStatus.DONE;
            }
            case RUNNING -> {
                return next == StrictPerformanceObligationPlanStatus.DONE;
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

    public void moveTo(StrictPerformanceObligationPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict performance obligation plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "strict performance obligation plan", code);
    }

    public double effectiveTotal() {
        return Math.round(amount * score * 100.0) / 100.0;
    }

    public StrictPerformanceObligationPlan copy() {
        return new StrictPerformanceObligationPlan(
                code,
                title,
                amount,
                unit,
                score,
                fxRate,
                graceDays,
                invoiceRef,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
