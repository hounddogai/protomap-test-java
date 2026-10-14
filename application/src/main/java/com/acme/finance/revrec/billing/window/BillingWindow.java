package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.text.Text;

/** A billing window as the billing team keeps it. */
public final class BillingWindow {
    private final String code;
    private final String title;
    private String entityCode;
    private String notes;
    private double interestRate;
    private BillingWindowStatus status;

    public BillingWindow(
            String code,
            String title,
            String entityCode,
            String notes,
            double interestRate,
            BillingWindowStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.notes = notes;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public BillingWindowStatus getStatus() {
        return status;
    }

    public void setStatus(BillingWindowStatus status) {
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

    public boolean canMoveTo(BillingWindowStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == BillingWindowStatus.SUSPENDED || next == BillingWindowStatus.CLOSED;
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

    public void moveTo(BillingWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return interestRate;
    }

    public BillingWindow copy() {
        return new BillingWindow(code, title, entityCode, notes, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
