package com.acme.finance.investor.commitment.digest;

import com.acme.finance.kit.text.Text;

/** A regional commitment assignment. Its code is unique within a tenant. */
public final class RegionalCommitmentAssignment {
    private final String code;
    private final String label;
    private int revision;
    private final double interestRate;
    private int createdAt;
    private final double fxRate;
    private final int retries;
    private final String counterparty;
    private final double exposure;
    private final String summary;
    private final String name;
    private RegionalCommitmentAssignmentStatus status;

    public RegionalCommitmentAssignment(
            String code,
            String label,
            int revision,
            double interestRate,
            int createdAt,
            double fxRate,
            int retries,
            String counterparty,
            double exposure,
            String summary,
            String name,
            RegionalCommitmentAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.interestRate = interestRate;
        this.createdAt = createdAt;
        this.fxRate = fxRate;
        this.retries = retries;
        this.counterparty = counterparty;
        this.exposure = exposure;
        this.summary = summary;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getRetries() {
        return retries;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getExposure() {
        return exposure;
    }

    public String getSummary() {
        return summary;
    }

    public String getName() {
        return name;
    }

    public RegionalCommitmentAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalCommitmentAssignmentStatus status) {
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

    public boolean canMoveTo(RegionalCommitmentAssignmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == RegionalCommitmentAssignmentStatus.REVOKED || next == RegionalCommitmentAssignmentStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == RegionalCommitmentAssignmentStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RegionalCommitmentAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional commitment assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedLoad() {
        return Math.round(((double) createdAt - (double) retries) * 100.0) / 100.0;
    }

    public RegionalCommitmentAssignment copy() {
        return new RegionalCommitmentAssignment(
                code,
                label,
                revision,
                interestRate,
                createdAt,
                fxRate,
                retries,
                counterparty,
                exposure,
                summary,
                name,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
