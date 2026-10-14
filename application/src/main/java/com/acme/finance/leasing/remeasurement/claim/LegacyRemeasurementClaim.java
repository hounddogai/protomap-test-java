package com.acme.finance.leasing.remeasurement.claim;

import com.acme.finance.kit.text.Text;

/** The record of a legacy remeasurement claim and its current status. */
public final class LegacyRemeasurementClaim {
    private final String code;
    private final String label;
    private final boolean archived;
    private final String reviewer;
    private final String title;
    private int createdAt;
    private final String ledgerCode;
    private LegacyRemeasurementClaimStatus status;

    public LegacyRemeasurementClaim(
            String code,
            String label,
            boolean archived,
            String reviewer,
            String title,
            int createdAt,
            String ledgerCode,
            LegacyRemeasurementClaimStatus status) {
        this.code = code;
        this.label = label;
        this.archived = archived;
        this.reviewer = reviewer;
        this.title = title;
        this.createdAt = createdAt;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getTitle() {
        return title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public LegacyRemeasurementClaimStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyRemeasurementClaimStatus status) {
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

    public boolean canMoveTo(LegacyRemeasurementClaimStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == LegacyRemeasurementClaimStatus.SCHEDULED || next == LegacyRemeasurementClaimStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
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

    public void moveTo(LegacyRemeasurementClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy remeasurement claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return (double) createdAt;
    }

    public LegacyRemeasurementClaim copy() {
        return new LegacyRemeasurementClaim(code, label, archived, reviewer, title, createdAt, ledgerCode, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
