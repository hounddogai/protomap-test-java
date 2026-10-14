package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.text.Text;

/** A pending deferral checkpoint as the deferral team keeps it. */
public final class PendingDeferralCheckpoint {
    private final String code;
    private String name;
    private double approvalLimit;
    private final double margin;
    private String label;
    private final String ledgerCode;
    private int expiresAt;
    private final String glAccount;
    private final int endsAt;
    private final int sequence;
    private PendingDeferralCheckpointStatus status;

    public PendingDeferralCheckpoint(
            String code,
            String name,
            double approvalLimit,
            double margin,
            String label,
            String ledgerCode,
            int expiresAt,
            String glAccount,
            int endsAt,
            int sequence,
            PendingDeferralCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.margin = margin;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.expiresAt = expiresAt;
        this.glAccount = glAccount;
        this.endsAt = endsAt;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public double getMargin() {
        return margin;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public int getSequence() {
        return sequence;
    }

    public PendingDeferralCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(PendingDeferralCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingDeferralCheckpointStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PendingDeferralCheckpointStatus.IN_REVIEW || next == PendingDeferralCheckpointStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == PendingDeferralCheckpointStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PendingDeferralCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending deferral checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "pending deferral checkpoint", code);
    }

    public double netLoad() {
        return Math.round(((double) endsAt - (double) expiresAt) * 100.0) / 100.0;
    }

    public PendingDeferralCheckpoint copy() {
        return new PendingDeferralCheckpoint(
                code,
                name,
                approvalLimit,
                margin,
                label,
                ledgerCode,
                expiresAt,
                glAccount,
                endsAt,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
