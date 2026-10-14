package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.text.Text;

/** The record of a primary fund proposal and its current status. */
public final class PrimaryFundProposal {
    private final String code;
    private final String title;
    private final boolean active;
    private final String ownerId;
    private final String segment;
    private final String checksum;
    private final int quantity;
    private PrimaryFundProposalStatus status;

    public PrimaryFundProposal(
            String code,
            String title,
            boolean active,
            String ownerId,
            String segment,
            String checksum,
            int quantity,
            PrimaryFundProposalStatus status) {
        this.code = code;
        this.title = title;
        this.active = active;
        this.ownerId = ownerId;
        this.segment = segment;
        this.checksum = checksum;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isActive() {
        return active;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getSegment() {
        return segment;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getQuantity() {
        return quantity;
    }

    public PrimaryFundProposalStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryFundProposalStatus status) {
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

    public boolean canMoveTo(PrimaryFundProposalStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PrimaryFundProposalStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == PrimaryFundProposalStatus.RETIRED;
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

    public void moveTo(PrimaryFundProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary fund proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "primary fund proposal", code);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public PrimaryFundProposal copy() {
        return new PrimaryFundProposal(code, title, active, ownerId, segment, checksum, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
