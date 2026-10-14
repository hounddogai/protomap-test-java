package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.text.Text;

/** The record of a rolling credit line proposal and its current status. */
public final class RollingCreditLineProposal {
    private final String code;
    private final String title;
    private final double interestRate;
    private final double margin;
    private final String glAccount;
    private final String ownerId;
    private int version;
    private final String source;
    private RollingCreditLineProposalStatus status;

    public RollingCreditLineProposal(
            String code,
            String title,
            double interestRate,
            double margin,
            String glAccount,
            String ownerId,
            int version,
            String source,
            RollingCreditLineProposalStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.margin = margin;
        this.glAccount = glAccount;
        this.ownerId = ownerId;
        this.version = version;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getMargin() {
        return margin;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getSource() {
        return source;
    }

    public RollingCreditLineProposalStatus getStatus() {
        return status;
    }

    public void setStatus(RollingCreditLineProposalStatus status) {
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

    public boolean canMoveTo(RollingCreditLineProposalStatus next) {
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
                return next == RollingCreditLineProposalStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == RollingCreditLineProposalStatus.SUSPENDED;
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

    public void moveTo(RollingCreditLineProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling credit line proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "rolling credit line proposal", code);
    }

    public double adjustedExposure() {
        return Math.round(margin * (double) version * 100.0) / 100.0;
    }

    public RollingCreditLineProposal copy() {
        return new RollingCreditLineProposal(
                code,
                title,
                interestRate,
                margin,
                glAccount,
                ownerId,
                version,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
