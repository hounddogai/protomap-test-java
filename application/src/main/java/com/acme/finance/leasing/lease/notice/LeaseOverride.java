package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.text.Text;

/** A lease override as the lease team keeps it. */
public final class LeaseOverride {
    private final String code;
    private final String label;
    private int version;
    private double interestRate;
    private final String country;
    private String ownerId;
    private final int batchSize;
    private final double margin;
    private final String counterparty;
    private final double score;
    private final String externalRef;
    private LeaseOverrideStatus status;

    public LeaseOverride(
            String code,
            String label,
            int version,
            double interestRate,
            String country,
            String ownerId,
            int batchSize,
            double margin,
            String counterparty,
            double score,
            String externalRef,
            LeaseOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.interestRate = interestRate;
        this.country = country;
        this.ownerId = ownerId;
        this.batchSize = batchSize;
        this.margin = margin;
        this.counterparty = counterparty;
        this.score = score;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getCountry() {
        return country;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getMargin() {
        return margin;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getScore() {
        return score;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public LeaseOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LeaseOverrideStatus next) {
        switch (status) {
            case NEW -> {
                return next == LeaseOverrideStatus.RUNNING || next == LeaseOverrideStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == LeaseOverrideStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LeaseOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netTotal() {
        return Math.round((margin - interestRate) * 100.0) / 100.0;
    }

    public LeaseOverride copy() {
        return new LeaseOverride(
                code,
                label,
                version,
                interestRate,
                country,
                ownerId,
                batchSize,
                margin,
                counterparty,
                score,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
