package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.text.Text;

/** A global validation claim. Its code is unique within a tenant. */
public final class GlobalValidationClaim {
    private String code;
    private String label;
    private String reviewer;
    private int revision;
    private final boolean pinned;
    private String ownerId;
    private GlobalValidationClaimStatus status;

    public GlobalValidationClaim(
            String code,
            String label,
            String reviewer,
            int revision,
            boolean pinned,
            String ownerId,
            GlobalValidationClaimStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.revision = revision;
        this.pinned = pinned;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public GlobalValidationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalValidationClaimStatus status) {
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

    public boolean canMoveTo(GlobalValidationClaimStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalValidationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global validation claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return (double) revision;
    }

    public GlobalValidationClaim copy() {
        return new GlobalValidationClaim(code, label, reviewer, revision, pinned, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
