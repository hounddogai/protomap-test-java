package com.acme.finance.revrec.billing.cycle;

import com.acme.finance.kit.text.Text;

/** One billing estimate, with what the planners need to act on it. */
public final class BillingEstimate {
    private final String code;
    private final String title;
    private final int bookingDate;
    private final String counterparty;
    private final String glAccount;
    private final double budget;
    private int createdAt;
    private BillingEstimateStatus status;

    public BillingEstimate(
            String code,
            String title,
            int bookingDate,
            String counterparty,
            String glAccount,
            double budget,
            int createdAt,
            BillingEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.counterparty = counterparty;
        this.glAccount = glAccount;
        this.budget = budget;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getBudget() {
        return budget;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public BillingEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(BillingEstimateStatus status) {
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

    public boolean canMoveTo(BillingEstimateStatus next) {
        switch (status) {
            case IDLE -> {
                return next == BillingEstimateStatus.WARMING;
            }
            case WARMING -> {
                return next == BillingEstimateStatus.DRAINING || next == BillingEstimateStatus.STOPPED;
            }
            case READY -> {
                return next == BillingEstimateStatus.STOPPED;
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

    public void moveTo(BillingEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "billing estimate", code);
    }

    public double netExposure() {
        return Math.round((budget + (double) createdAt) * 100.0) / 100.0;
    }

    public BillingEstimate copy() {
        return new BillingEstimate(code, title, bookingDate, counterparty, glAccount, budget, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
