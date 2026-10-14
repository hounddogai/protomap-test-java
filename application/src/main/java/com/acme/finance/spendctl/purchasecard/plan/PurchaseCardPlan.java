package com.acme.finance.spendctl.purchasecard.plan;

import com.acme.finance.kit.text.Text;

/** One purchase card plan, with what the planners need to act on it. */
public final class PurchaseCardPlan {
    private String code;
    private String title;
    private final double discount;
    private double interestRate;
    private int bookingDate;
    private String glAccount;
    private PurchaseCardPlanStatus status;

    public PurchaseCardPlan(
            String code,
            String title,
            double discount,
            double interestRate,
            int bookingDate,
            String glAccount,
            PurchaseCardPlanStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.interestRate = interestRate;
        this.bookingDate = bookingDate;
        this.glAccount = glAccount;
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

    public double getDiscount() {
        return discount;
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

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public PurchaseCardPlanStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardPlanStatus status) {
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

    public boolean canMoveTo(PurchaseCardPlanStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PurchaseCardPlanStatus.READY || next == PurchaseCardPlanStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PurchaseCardPlanStatus.DRAINING;
            }
            case DRAINING -> {
                return next == PurchaseCardPlanStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netValue() {
        return Math.round(((double) bookingDate - discount) * 100.0) / 100.0;
    }

    public PurchaseCardPlan copy() {
        return new PurchaseCardPlan(code, title, discount, interestRate, bookingDate, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
