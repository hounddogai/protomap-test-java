package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.text.Text;

/** A reconciliation claim. Its code is unique within a tenant. */
public final class ReconciliationClaim {
    private final String code;
    private String label;
    private int retries;
    private String ownerId;
    private final String name;
    private ReconciliationClaimStatus status;

    public ReconciliationClaim(
            String code,
            String label,
            int retries,
            String ownerId,
            String name,
            ReconciliationClaimStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.ownerId = ownerId;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getName() {
        return name;
    }

    public ReconciliationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReconciliationClaimStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == ReconciliationClaimStatus.REVOKED || next == ReconciliationClaimStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return (double) retries;
    }

    public ReconciliationClaim copy() {
        return new ReconciliationClaim(code, label, retries, ownerId, name, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
