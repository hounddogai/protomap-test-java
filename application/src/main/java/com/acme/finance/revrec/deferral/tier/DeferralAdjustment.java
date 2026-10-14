package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.text.Text;

/** A deferral adjustment as the deferral team keeps it. */
public final class DeferralAdjustment {
    private final String code;
    private String title;
    private int batchSize;
    private double cost;
    private double interestRate;
    private final int bookingDate;
    private DeferralAdjustmentStatus status;

    public DeferralAdjustment(
            String code,
            String title,
            int batchSize,
            double cost,
            double interestRate,
            int bookingDate,
            DeferralAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.cost = cost;
        this.interestRate = interestRate;
        this.bookingDate = bookingDate;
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

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public DeferralAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralAdjustmentStatus status) {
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

    public boolean canMoveTo(DeferralAdjustmentStatus next) {
        switch (status) {
            case IDLE -> {
                return next == DeferralAdjustmentStatus.WARMING;
            }
            case WARMING -> {
                return next == DeferralAdjustmentStatus.READY || next == DeferralAdjustmentStatus.DRAINING;
            }
            case READY -> {
                return next == DeferralAdjustmentStatus.DRAINING || next == DeferralAdjustmentStatus.STOPPED;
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

    public void moveTo(DeferralAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "deferral adjustment", code);
    }

    public double adjustedTotal() {
        return Math.round((double) batchSize * (double) bookingDate * 100.0) / 100.0;
    }

    public DeferralAdjustment copy() {
        return new DeferralAdjustment(code, title, batchSize, cost, interestRate, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
