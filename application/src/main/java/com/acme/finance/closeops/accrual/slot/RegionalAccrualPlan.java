package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.text.Text;

/** The record of a regional accrual plan and its current status. */
public final class RegionalAccrualPlan {
    private final String code;
    private final String title;
    private final double ceiling;
    private final double principal;
    private final double rate;
    private final int bookingDate;
    private final double weight;
    private RegionalAccrualPlanStatus status;

    public RegionalAccrualPlan(
            String code,
            String title,
            double ceiling,
            double principal,
            double rate,
            int bookingDate,
            double weight,
            RegionalAccrualPlanStatus status) {
        this.code = code;
        this.title = title;
        this.ceiling = ceiling;
        this.principal = principal;
        this.rate = rate;
        this.bookingDate = bookingDate;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getRate() {
        return rate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getWeight() {
        return weight;
    }

    public RegionalAccrualPlanStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalAccrualPlanStatus status) {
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

    public boolean canMoveTo(RegionalAccrualPlanStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RegionalAccrualPlanStatus.REJECTED || next == RegionalAccrualPlanStatus.WITHDRAWN;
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
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalAccrualPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional accrual plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "regional accrual plan", code);
    }

    public double weightedVolume() {
        return Math.round(((double) bookingDate + ceiling) * 100.0) / 100.0;
    }

    public RegionalAccrualPlan copy() {
        return new RegionalAccrualPlan(code, title, ceiling, principal, rate, bookingDate, weight, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
