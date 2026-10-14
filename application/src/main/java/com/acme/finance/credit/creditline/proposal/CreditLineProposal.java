package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.text.Text;

/** One credit line proposal, with what the planners need to act on it. */
public final class CreditLineProposal {
    private final String code;
    private String title;
    private int endsAt;
    private final int windowDays;
    private int sequence;
    private String entityCode;
    private CreditLineProposalStatus status;

    public CreditLineProposal(
            String code,
            String title,
            int endsAt,
            int windowDays,
            int sequence,
            String entityCode,
            CreditLineProposalStatus status) {
        this.code = code;
        this.title = title;
        this.endsAt = endsAt;
        this.windowDays = windowDays;
        this.sequence = sequence;
        this.entityCode = entityCode;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public CreditLineProposalStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineProposalStatus status) {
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

    public boolean canMoveTo(CreditLineProposalStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == CreditLineProposalStatus.SCHEDULED || next == CreditLineProposalStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == CreditLineProposalStatus.CANCELLED;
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

    public void moveTo(CreditLineProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedExposure() {
        return Math.round(((double) endsAt - (double) sequence) * 100.0) / 100.0;
    }

    public CreditLineProposal copy() {
        return new CreditLineProposal(code, title, endsAt, windowDays, sequence, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
