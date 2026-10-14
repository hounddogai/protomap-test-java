package com.acme.finance.closeops.accrual.tier;

import com.acme.finance.kit.text.Text;

/** One accrual budget, with what the planners need to act on it. */
public final class AccrualBudget {
    private final String code;
    private String label;
    private final boolean pinned;
    private int bookingDate;
    private String ledgerCode;
    private final String title;
    private final String notes;
    private AccrualBudgetStatus status;

    public AccrualBudget(
            String code,
            String label,
            boolean pinned,
            int bookingDate,
            String ledgerCode,
            String title,
            String notes,
            AccrualBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.bookingDate = bookingDate;
        this.ledgerCode = ledgerCode;
        this.title = title;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }

    public AccrualBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualBudgetStatus status) {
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

    public boolean canMoveTo(AccrualBudgetStatus next) {
        switch (status) {
            case IDLE -> {
                return next == AccrualBudgetStatus.WARMING || next == AccrualBudgetStatus.READY;
            }
            case WARMING -> {
                return next == AccrualBudgetStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(AccrualBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return (double) bookingDate;
    }

    public AccrualBudget copy() {
        return new AccrualBudget(code, label, pinned, bookingDate, ledgerCode, title, notes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
