package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.text.Text;

/** The record of a policy breach proposal and its current status. */
public final class PolicyBreachProposal {
    private final String code;
    private final String title;
    private final String counterparty;
    private int version;
    private final int bookingDate;
    private PolicyBreachProposalStatus status;

    public PolicyBreachProposal(
            String code,
            String title,
            String counterparty,
            int version,
            int bookingDate,
            PolicyBreachProposalStatus status) {
        this.code = code;
        this.title = title;
        this.counterparty = counterparty;
        this.version = version;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public PolicyBreachProposalStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PolicyBreachProposalStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == PolicyBreachProposalStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "policy breach proposal", code);
    }

    public double projectedExposure() {
        return Math.round(((double) version - (double) bookingDate) * 100.0) / 100.0;
    }

    public PolicyBreachProposal copy() {
        return new PolicyBreachProposal(code, title, counterparty, version, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
