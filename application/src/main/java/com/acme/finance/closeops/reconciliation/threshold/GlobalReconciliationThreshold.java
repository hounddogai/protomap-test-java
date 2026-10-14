package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a global reconciliation threshold and its current status. */
public final class GlobalReconciliationThreshold {
    private final String code;
    private final String label;
    private final int graceDays;
    private final String externalRef;
    private int startsAt;
    private final String contactEmail;
    private final String description;
    private final String ownerId;
    private final double approvalLimit;
    private GlobalReconciliationThresholdStatus status;

    public GlobalReconciliationThreshold(
            String code,
            String label,
            int graceDays,
            String externalRef,
            int startsAt,
            String contactEmail,
            String description,
            String ownerId,
            double approvalLimit,
            GlobalReconciliationThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.externalRef = externalRef;
        this.startsAt = startsAt;
        this.contactEmail = contactEmail;
        this.description = description;
        this.ownerId = ownerId;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getDescription() {
        return description;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public GlobalReconciliationThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalReconciliationThresholdStatus status) {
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

    public boolean canMoveTo(GlobalReconciliationThresholdStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == GlobalReconciliationThresholdStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(GlobalReconciliationThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global reconciliation threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "global reconciliation threshold", code);
    }

    public double projectedValue() {
        return Math.round((double) graceDays * approvalLimit * 100.0) / 100.0;
    }

    public GlobalReconciliationThreshold copy() {
        return new GlobalReconciliationThreshold(
                code,
                label,
                graceDays,
                externalRef,
                startsAt,
                contactEmail,
                description,
                ownerId,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
