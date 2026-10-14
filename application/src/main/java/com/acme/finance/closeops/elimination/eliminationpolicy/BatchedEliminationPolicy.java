package com.acme.finance.closeops.elimination.eliminationpolicy;

import com.acme.finance.kit.text.Text;

/** A batched elimination policy. Its code is unique within a tenant. */
public final class BatchedEliminationPolicy {
    private String code;
    private String label;
    private final boolean archived;
    private final String ownerId;
    private String entityCode;
    private final String country;
    private final int limit;
    private final boolean approved;
    private double score;
    private BatchedEliminationPolicyStatus status;

    public BatchedEliminationPolicy(
            String code,
            String label,
            boolean archived,
            String ownerId,
            String entityCode,
            String country,
            int limit,
            boolean approved,
            double score,
            BatchedEliminationPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.archived = archived;
        this.ownerId = ownerId;
        this.entityCode = entityCode;
        this.country = country;
        this.limit = limit;
        this.approved = approved;
        this.score = score;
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

    public boolean isArchived() {
        return archived;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getCountry() {
        return country;
    }

    public int getLimit() {
        return limit;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public BatchedEliminationPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedEliminationPolicyStatus status) {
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

    public boolean canMoveTo(BatchedEliminationPolicyStatus next) {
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

    public void moveTo(BatchedEliminationPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched elimination policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netVolume() {
        return Math.round((score - (double) limit) * 100.0) / 100.0;
    }

    public BatchedEliminationPolicy copy() {
        return new BatchedEliminationPolicy(
                code,
                label,
                archived,
                ownerId,
                entityCode,
                country,
                limit,
                approved,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
