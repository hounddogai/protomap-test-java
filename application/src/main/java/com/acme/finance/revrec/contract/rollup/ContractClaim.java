package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.text.Text;

/** A contract claim. Its code is unique within a tenant. */
public final class ContractClaim {
    private String code;
    private String title;
    private final double ceiling;
    private String notes;
    private final int bookingDate;
    private ContractClaimStatus status;

    public ContractClaim(
            String code,
            String title,
            double ceiling,
            String notes,
            int bookingDate,
            ContractClaimStatus status) {
        this.code = code;
        this.title = title;
        this.ceiling = ceiling;
        this.notes = notes;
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

    public double getCeiling() {
        return ceiling;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public ContractClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ContractClaimStatus status) {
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

    public boolean canMoveTo(ContractClaimStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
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

    public void moveTo(ContractClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedVolume() {
        return Math.round(((double) bookingDate - ceiling) * 100.0) / 100.0;
    }

    public ContractClaim copy() {
        return new ContractClaim(code, title, ceiling, notes, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
