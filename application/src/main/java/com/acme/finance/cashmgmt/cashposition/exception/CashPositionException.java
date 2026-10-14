package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.text.Text;

/** A cash position exception as the cash position team keeps it. */
public final class CashPositionException {
    private final String code;
    private final String name;
    private final double discount;
    private final double budget;
    private final double amount;
    private final int tenorDays;
    private final String title;
    private final String channel;
    private CashPositionExceptionStatus status;

    public CashPositionException(
            String code,
            String name,
            double discount,
            double budget,
            double amount,
            int tenorDays,
            String title,
            String channel,
            CashPositionExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.budget = budget;
        this.amount = amount;
        this.tenorDays = tenorDays;
        this.title = title;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public double getBudget() {
        return budget;
    }

    public double getAmount() {
        return amount;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getTitle() {
        return title;
    }

    public String getChannel() {
        return channel;
    }

    public CashPositionExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CashPositionExceptionStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == CashPositionExceptionStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                return next == CashPositionExceptionStatus.IN_PROGRESS || next == CashPositionExceptionStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CashPositionExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "cash position exception", code);
    }

    public double netLoad() {
        return Math.round(amount * (double) tenorDays * 100.0) / 100.0;
    }

    public CashPositionException copy() {
        return new CashPositionException(code, name, discount, budget, amount, tenorDays, title, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
