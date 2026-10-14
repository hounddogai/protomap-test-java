package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.text.Text;

/** One contract rollup, with what the planners need to act on it. */
public final class ContractRollup {
    private String code;
    private String title;
    private int expiresAt;
    private int bookingDate;
    private final double amount;
    private ContractRollupStatus status;

    public ContractRollup(
            String code,
            String title,
            int expiresAt,
            int bookingDate,
            double amount,
            ContractRollupStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.bookingDate = bookingDate;
        this.amount = amount;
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

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public double getAmount() {
        return amount;
    }

    public ContractRollupStatus getStatus() {
        return status;
    }

    public void setStatus(ContractRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ContractRollupStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ContractRollupStatus.ACTIVE;
            }
            case PENDING -> {
                return next == ContractRollupStatus.ACTIVE || next == ContractRollupStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ContractRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedVolume() {
        return Math.round((double) expiresAt * amount * 100.0) / 100.0;
    }

    public ContractRollup copy() {
        return new ContractRollup(code, title, expiresAt, bookingDate, amount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
