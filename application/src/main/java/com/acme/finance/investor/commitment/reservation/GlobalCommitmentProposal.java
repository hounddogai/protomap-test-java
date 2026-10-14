package com.acme.finance.investor.commitment.reservation;

import com.acme.finance.kit.text.Text;

/** The record of a global commitment proposal and its current status. */
public final class GlobalCommitmentProposal {
    private final String code;
    private String title;
    private final String ledgerCode;
    private final String currency;
    private final int sequence;
    private double ratio;
    private final int capacity;
    private double score;
    private final int limit;
    private GlobalCommitmentProposalStatus status;

    public GlobalCommitmentProposal(
            String code,
            String title,
            String ledgerCode,
            String currency,
            int sequence,
            double ratio,
            int capacity,
            double score,
            int limit,
            GlobalCommitmentProposalStatus status) {
        this.code = code;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.currency = currency;
        this.sequence = sequence;
        this.ratio = ratio;
        this.capacity = capacity;
        this.score = score;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getCurrency() {
        return currency;
    }

    public int getSequence() {
        return sequence;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getLimit() {
        return limit;
    }

    public GlobalCommitmentProposalStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalCommitmentProposalStatus status) {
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

    public boolean canMoveTo(GlobalCommitmentProposalStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == GlobalCommitmentProposalStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == GlobalCommitmentProposalStatus.COMPLETED;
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

    public void moveTo(GlobalCommitmentProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global commitment proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveExposure() {
        return Math.round(((double) sequence - ratio) * 100.0) / 100.0;
    }

    public GlobalCommitmentProposal copy() {
        return new GlobalCommitmentProposal(
                code,
                title,
                ledgerCode,
                currency,
                sequence,
                ratio,
                capacity,
                score,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
