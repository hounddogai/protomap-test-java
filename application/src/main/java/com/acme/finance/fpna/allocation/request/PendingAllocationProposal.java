package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.text.Text;

/** The record of a pending allocation proposal and its current status. */
public final class PendingAllocationProposal {
    private final String code;
    private final String title;
    private String externalRef;
    private final double score;
    private String currency;
    private final String ownerId;
    private PendingAllocationProposalStatus status;

    public PendingAllocationProposal(
            String code,
            String title,
            String externalRef,
            double score,
            String currency,
            String ownerId,
            PendingAllocationProposalStatus status) {
        this.code = code;
        this.title = title;
        this.externalRef = externalRef;
        this.score = score;
        this.currency = currency;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getScore() {
        return score;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public PendingAllocationProposalStatus getStatus() {
        return status;
    }

    public void setStatus(PendingAllocationProposalStatus status) {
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

    public boolean canMoveTo(PendingAllocationProposalStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == PendingAllocationProposalStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingAllocationProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending allocation proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return score;
    }

    public PendingAllocationProposal copy() {
        return new PendingAllocationProposal(code, title, externalRef, score, currency, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
