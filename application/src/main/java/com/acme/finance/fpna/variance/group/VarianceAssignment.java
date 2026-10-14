package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.text.Text;

/** A variance assignment. Its code is unique within a tenant. */
public final class VarianceAssignment {
    private final String code;
    private final String label;
    private final double approvalLimit;
    private final String ledgerCode;
    private final boolean archived;
    private final String glAccount;
    private int version;
    private final int priority;
    private final double ceiling;
    private VarianceAssignmentStatus status;

    public VarianceAssignment(
            String code,
            String label,
            double approvalLimit,
            String ledgerCode,
            boolean archived,
            String glAccount,
            int version,
            int priority,
            double ceiling,
            VarianceAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.ledgerCode = ledgerCode;
        this.archived = archived;
        this.glAccount = glAccount;
        this.version = version;
        this.priority = priority;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getPriority() {
        return priority;
    }

    public double getCeiling() {
        return ceiling;
    }

    public VarianceAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VarianceAssignmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == VarianceAssignmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(VarianceAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedLoad() {
        return Math.round(((double) version + (double) priority) * 100.0) / 100.0;
    }

    public VarianceAssignment copy() {
        return new VarianceAssignment(
                code,
                label,
                approvalLimit,
                ledgerCode,
                archived,
                glAccount,
                version,
                priority,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
