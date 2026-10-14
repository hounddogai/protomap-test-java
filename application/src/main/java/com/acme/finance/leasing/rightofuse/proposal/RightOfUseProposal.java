package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.text.Text;

/** A right of use proposal as the right of use team keeps it. */
public final class RightOfUseProposal {
    private final String code;
    private final String name;
    private final double interestRate;
    private final String entityCode;
    private final int quantity;
    private final String ledgerCode;
    private final String contactEmail;
    private final int bookingDate;
    private RightOfUseProposalStatus status;

    public RightOfUseProposal(
            String code,
            String name,
            double interestRate,
            String entityCode,
            int quantity,
            String ledgerCode,
            String contactEmail,
            int bookingDate,
            RightOfUseProposalStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.entityCode = entityCode;
        this.quantity = quantity;
        this.ledgerCode = ledgerCode;
        this.contactEmail = contactEmail;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public RightOfUseProposalStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseProposalStatus status) {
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

    public boolean canMoveTo(RightOfUseProposalStatus next) {
        switch (status) {
            case NEW -> {
                return next == RightOfUseProposalStatus.RUNNING || next == RightOfUseProposalStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RightOfUseProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "right of use proposal", code);
    }

    public double netTotal() {
        return Math.round(((double) bookingDate - (double) quantity) * 100.0) / 100.0;
    }

    public RightOfUseProposal copy() {
        return new RightOfUseProposal(
                code,
                name,
                interestRate,
                entityCode,
                quantity,
                ledgerCode,
                contactEmail,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
